package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.ICriterioInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.criterioTipoInputs.*;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.colecciones.ConsensoTransformer;
import dds.ar.utn.agregador.models.entities.colecciones.CriterioFactory;
import dds.ar.utn.agregador.models.entities.colecciones.ICriterio;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.IModoDeNavegacion;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.ModoDeNavegacion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;
import dds.ar.utn.agregador.models.exceptions.ColeccionNoExisteException;
import dds.ar.utn.agregador.models.exceptions.ModoDeNavegacionNoEspecificadoException;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import dds.ar.utn.agregador.models.repositories.IColeccionRepository;

import dds.ar.utn.agregador.services.IColeccionForSchedulerService;
import dds.ar.utn.agregador.services.IColeccionService;
import dds.ar.utn.agregador.services.IHechoForColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class ColeccionService implements IColeccionService, IColeccionForSchedulerService {

    @Autowired
    private IColeccionRepository coleccionRepository;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IHechoForColeccionService hechoForColeccionService;

    @Override
    public List<ColeccionOutputDTO> findAll() {
        List<Coleccion> colecciones = this.coleccionRepository.findAll();
        return colecciones.stream().map(this::coleccionOutputDTO).toList();
    }

    @Override
    public ColeccionOutputDTO findByHandle(String handle) {
        Coleccion coleccion = coleccionRepository.findByHandle(handle);
        return coleccionOutputDTO(coleccion);
    }

    @Override
    public ColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO, ICriterioInputDTO...criteriosInputDTO) {

        ICriterio[] criteriosDePertenencia = null;

        if (criteriosInputDTO != null) {
            criteriosDePertenencia = Arrays.stream(criteriosInputDTO).map(this::obtenerCriterio).toArray(ICriterio[]::new);
        }

        String handle = UUID.randomUUID().toString().replaceAll("-", "");
        Coleccion coleccion = Coleccion.of(
                handle,
                coleccionInputDTO.getTitulo(),
                coleccionInputDTO.getDescripcion(),
                coleccionInputDTO.getConsensosDeseados().stream().map(ConsensoTransformer::transformar).collect(Collectors.toList()));
        coleccion.agregarCriterios(criteriosDePertenencia);

        List<Hecho> hechos = hechoForColeccionService.buscarTodosLosHechosActuales().block(); //aca .block() porque debemos esperar si o si antes de seguir

        assert hechos != null;
        hechos.forEach(coleccion::agregarHechoSiCumpleCriterios);

        coleccionRepository.save(coleccion);

        return coleccionOutputDTO(coleccion);
    }

    @Override
    public void eliminar(String handle) {
            Coleccion coleccion = coleccionRepository.findByHandle(handle);
            if(coleccion==null){
                throw new ColeccionNoExisteException(handle);
            }else{
                coleccionRepository.delete(coleccion);
            }
    }

    @Override
    public List<HechoOutputDTO> navegarColeccion(String handle, ModoDeNavegacion codigoDeModoDeNavegacion, ICriterioInputDTO... criteriosInputDTO) {
        ICriterio[] criterios = criteriosInputDTO == null
                ? null
                : Arrays.stream(criteriosInputDTO)
                    .map(this::obtenerCriterio)
                    .toArray(ICriterio[]::new);
        Coleccion coleccion = coleccionRepository.findByHandle(handle);

        if(coleccion == null){
            throw new ColeccionNoExisteException("La coleccion con el handle " + handle + " no existe.");
        }

        if (codigoDeModoDeNavegacion == null) {
            throw new ModoDeNavegacionNoEspecificadoException("El modo de navegación no fue especificado");
        }
        IModoDeNavegacion modoDeNavegacion = codigoDeModoDeNavegacion.crearModo();
        //todo obtener hechos en coleccion (entidad)
        List<Hecho> listaDeHechos = modoDeNavegacion.obtenerHechosAcordeAModo(coleccion);

        return listaDeHechos.stream().map(HechoOutputDTO::of).toList();
    }

    @Override
    public boolean establecerCriteriosDePertenencia(String handle, ICriterioInputDTO... criteriosInputDTO) {
        ICriterio[] criterios = Arrays.stream(criteriosInputDTO)
                .map(this::obtenerCriterio)
                .toArray(ICriterio[]::new);

        Coleccion coleccion = coleccionRepository.findByHandle(handle);
        if(coleccion == null)
            throw new ColeccionNoExisteException("La coleccion con el handle " + handle + " no existe.");
        coleccion.agregarCriterios(criterios);
        coleccion.setFechaUltimaModificacionDeCriteriosDePertenencia(LocalDateTime.now());
        return true;
    }

    public ICriterio obtenerCriterio(ICriterioInputDTO criterioInputDTO){ //todo esta funcion no debería tenerla el COleccionService pero bueno, como todavía no exponemos lo dejo asi
        if(criterioInputDTO instanceof CriterioCategoriaInputDTO){
            Categoria categoria = categoriaRepository.findByNameAndSaveIfNotExist(((CriterioCategoriaInputDTO) criterioInputDTO).getNombreCategoria());
            return CriterioFactory.crearCriterioCategoria(categoria);
        }
        if(criterioInputDTO instanceof CriterioDescripcionInputDTO){
            return CriterioFactory.crearCriterioDescripcion(((CriterioDescripcionInputDTO) criterioInputDTO).getDescripcion());
        }
        if(criterioInputDTO instanceof CriterioEtiquetaInputDTO){
            Etiqueta etiqueta = Etiqueta.of(((CriterioEtiquetaInputDTO) criterioInputDTO).getNombreEtiqueta(),((CriterioEtiquetaInputDTO) criterioInputDTO).getDescripcionEtiqueta() );
            return CriterioFactory.crearCriterioEtiqueta(etiqueta);
        }
        if(criterioInputDTO instanceof CriterioIntervaloDeTiempoInputDTO){
            return CriterioFactory.crearCriterioIntervaloDeTiempo(
                    LocalDate.parse(((CriterioIntervaloDeTiempoInputDTO) criterioInputDTO).getFechaBase(),DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                    LocalDate.parse(((CriterioIntervaloDeTiempoInputDTO) criterioInputDTO).getFechaFinal(),DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        }
        if(criterioInputDTO instanceof CriterioOrigenInputDTO){
            String nombreOrigen = ((CriterioOrigenInputDTO) criterioInputDTO).getNombreOrigen();
            String idOrigen = ((CriterioOrigenInputDTO) criterioInputDTO).getIdOrigen();
            //todo obtener origen con el nombre del origen y su id
            return CriterioFactory.crearCriterioOrigen(origen);

        }
        if(criterioInputDTO instanceof CriterioTituloInputDTO){
            return CriterioFactory.crearCriterioTitulo(((CriterioTituloInputDTO) criterioInputDTO).getTitulo());
        }
        if(criterioInputDTO instanceof CriterioUbicacionInputDTO){
            double latitud = ((CriterioUbicacionInputDTO) criterioInputDTO).getLatitud();
            double longitud = ((CriterioUbicacionInputDTO) criterioInputDTO).getLongitud();
            return CriterioFactory.crearCriterioUbicacion(Ubicacion.of(latitud,longitud));
        }
        return null;
    }

    @Override
    public Mono<Void> actualizarColecciones() {
        List<Coleccion> colecciones = coleccionRepository.findAll();
        List<Hecho> todosLosHechosNoEliminadosDelRepositorio= hechoForColeccionService.buscarTodosLosHechosDelRepositorioNoEliminados();
        List<Hecho> todosLosHechosNoEliminadosDelRepositorioNuevosOModificados = todosLosHechosNoEliminadosDelRepositorio.stream().filter(this::hechoRecibioDatosHaceMenosDeUnaHora).toList();
        //todo pedir todos los hechos proxy de nuevo SI ALGUNA COLECCION CAMBIO DE CRITERIO
        return Flux.fromStream(colecciones.stream())
                .flatMap(c -> {c.quitarHechosEliminados();return Mono.just(c);})
                .flatMap(c->{
                    if(this.coleccionCambioDeCriterioHaceMenosDeUnaHora(c)){
                        c.vaciar();
                        todosLosHechosNoEliminadosDelRepositorio.forEach(c::agregarHechoSiCumpleCriterios);
                    }else{
                        todosLosHechosNoEliminadosDelRepositorioNuevosOModificados.forEach(c::agregarHechoSiCumpleCriterios);
                        //todo agregar los hechos proxy OBTENIDOS EN EL IF ANTERIOR
                    }
                    return Mono.empty();
                })
                .onErrorResume(e->{
                    //todo loggeamos la operacion
                    return Mono.empty();
                })
                .then();

        //todo coleccion service puede pedirle los hechos proxy y los hechos del repositorio por separado, luego un metodo interno los unifica, pero
            //o sea ahora se hace al hechoForColeccionService-> buscarTodosLosHechosActuales y buscarTodosLosHechosDelRepositorio
            // la idea es hacer el buscarTodosLosHechosActuales un metodo interno que implementa dos metodos hacia el hechoservice: buscarTodosLosHechosDelRepositorioNoEliminados y buscarTodosLosHechosProxy
    }

    private ColeccionOutputDTO coleccionOutputDTO(Coleccion coleccion) {
        return ColeccionOutputDTO.of(coleccion);
    }

    private boolean coleccionCambioDeCriterioHaceMenosDeUnaHora(Coleccion coleccion){
        Duration duration = Duration.between(coleccion.getFechaUltimoIngresoDeCriterioDePertenencia(), LocalDateTime.now());
        return duration.toHours() < 1 && duration.toMinutes() >= 0;
    }

    private boolean hechoRecibioDatosHaceMenosDeUnaHora(Hecho hecho){
        Duration duration = Duration.between(hecho.getMetaInfo().getUltimoIngresoDeDatos(), LocalDateTime.now());
        return duration.toHours() < 1 && duration.toMinutes() >= 0;
    }
}