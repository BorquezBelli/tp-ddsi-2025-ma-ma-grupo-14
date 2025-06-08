package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriterioDePertenenciaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.ICondicionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.condicionesTipoInputs.*;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.colecciones.CondicionFactory;
import dds.ar.utn.agregador.models.entities.colecciones.CriterioDePertenencia;
import dds.ar.utn.agregador.models.entities.colecciones.ICondicion;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.IAlgoritmoConsenso;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.ModoDeNavegacion;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.ModoDeNavegacionTransformer;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.OriginTransformer;
import dds.ar.utn.agregador.models.exceptions.ColeccionNoExisteException;
import dds.ar.utn.agregador.models.exceptions.CondicionesInvalidasException;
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
    public ColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO, CriterioDePertenenciaInputDTO criterioDePertenenciaInputDTO) {

        CriterioDePertenencia criterioDePertenencia =null;
        if(criterioDePertenenciaInputDTO!=null){
            criterioDePertenencia= new CriterioDePertenencia(); //todo en realidad deberiamos poder meterle condiciones tambien
        }

        String handle = UUID.randomUUID().toString().replaceAll("-", ""); //service genera handle
        Coleccion coleccion = Coleccion.of(handle,coleccionInputDTO.getTitulo(),coleccionInputDTO.getDescripcion());//service crea coleccion (le pasa handle)
        coleccion.setCriterioDePertenencia(criterioDePertenencia);

        List<Hecho> hechos = hechoForColeccionService.buscarTodosLosHechosActuales().block(); //aca .block() porque debemos esperar si o si antes de seguir

        assert hechos != null;
        hechos.forEach(coleccion::agregarHechoSiCumpleCriterio);

        coleccionRepository.save(coleccion);//service hace save(coleccion)

        //todo al crear colección, se debe de poder meter algoritmo de consenso o no
        //para meter un algoritmo hay varias maneras de hacerlo
        //una que se me ocurre es, al crear una coleccion y querer meterle un algoritmo de consenso, pasarle un enum y en base a ese meterle un algoritmo u otro
        //igual esa solucion te re limita la expansibilidad, pero bueno es una que se me ocurrio asi nomas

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
    public List<HechoOutputDTO> navegarColeccion(String handle, String modoDeNavegacion, ICondicionInputDTO... condicionesInputDTO) {
        ICondicion[] condiciones = condicionesInputDTO == null
                ? null
                : Arrays.stream(condicionesInputDTO)
                    .map(this::obtenerCondicion)
                    .toArray(ICondicion[]::new);
        Coleccion coleccion = coleccionRepository.findByHandle(handle);
        if(coleccion == null){
            throw new ColeccionNoExisteException("La coleccion con el handle " + handle + " no existe.");
        }
        List<Hecho> listaDeHechos = coleccion.obtenerHechos(condiciones);
        ModoDeNavegacion modo = ModoDeNavegacionTransformer.transform(modoDeNavegacion);
        return listaDeHechos == null
                ? null
                : listaDeHechos.stream()
                .filter(h->esHechoValido(h, modo, coleccion.getAlgoritmoConsenso()))
                .map(HechoOutputDTO::of)
                .toList();
    }

    public boolean esHechoValido(Hecho hecho, ModoDeNavegacion modo, IAlgoritmoConsenso algoritmo) {
        if(modo == ModoDeNavegacion.IRRESTRICTA || algoritmo == null){
            return true;
        }
        return algoritmo.esHechoConsensuado(hecho);
    }

    @Override
    public boolean establecerCriterioDePertenencia(String handle, ICondicionInputDTO... condicionesInputDTO) {
        ICondicion[] condiciones = Arrays.stream(condicionesInputDTO)
                .map(this::obtenerCondicion)
                .toArray(ICondicion[]::new);
        CriterioDePertenencia criterioDePertenencia = new CriterioDePertenencia();
        if(criterioDePertenencia.agregarCondiciones(condiciones)){
            Coleccion coleccion = coleccionRepository.findByHandle(handle);
            if(coleccion == null)
                throw new ColeccionNoExisteException("La coleccion con el handle " + handle + " no existe.");
            coleccion.setCriterioDePertenencia(criterioDePertenencia);
            coleccion.setFechaUltimoIngresoDeCriterioDePertenencia(LocalDateTime.now());
            return true;
        }else{
            throw new CondicionesInvalidasException("Las condiciones ingresadas no son validas");
        }
    }

    public ICondicion obtenerCondicion(ICondicionInputDTO condicionInputDTO){ //todo esta funcion no debería tenerla el COleccionService pero bueno, como todavía no exponemos lo dejo asi
        if(condicionInputDTO instanceof CondicionCategoriaInputDTO){
            Categoria categoria = categoriaRepository.findByNameAndSaveIfNotExist(((CondicionCategoriaInputDTO) condicionInputDTO).getCategoria());
            return CondicionFactory.crearCondicionCategoria(categoria);
        }
        if(condicionInputDTO instanceof CondicionDescripcionInputDTO){
            return CondicionFactory.crearCondicionDescripcion(((CondicionDescripcionInputDTO) condicionInputDTO).getDescripcion());
        }
        if(condicionInputDTO instanceof CondicionEtiquetaInputDTO){
            Etiqueta etiqueta = Etiqueta.of(((CondicionEtiquetaInputDTO) condicionInputDTO).getNombre());
            return CondicionFactory.crearCondicionEtiqueta(etiqueta);
        }
        if(condicionInputDTO instanceof CondicionIntervaloDeTiempoInputDTO){
            return CondicionFactory.crearCondicionIntervaloDeTiempo(
                    LocalDate.parse(((CondicionIntervaloDeTiempoInputDTO) condicionInputDTO).getFechaBase(),DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                    LocalDate.parse(((CondicionIntervaloDeTiempoInputDTO) condicionInputDTO).getFechaFinal(),DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        }
        if(condicionInputDTO instanceof CondicionOrigenInputDTO){
            return CondicionFactory.crearCondicionOrigen(OriginTransformer.transform(((CondicionOrigenInputDTO) condicionInputDTO).getOrigen()));
        }
        if(condicionInputDTO instanceof CondicionTituloInputDTO){
            return CondicionFactory.crearCondicionTitulo(((CondicionTituloInputDTO) condicionInputDTO).getTitulo());
        }
        if(condicionInputDTO instanceof CondicionUbicacionInputDTO){
            double latitud = ((CondicionUbicacionInputDTO) condicionInputDTO).getLatitud();
            double longitud = ((CondicionUbicacionInputDTO) condicionInputDTO).getLongitud();
            return CondicionFactory.crearCondicionUbicacion(Ubicacion.of(latitud,longitud));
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
                        todosLosHechosNoEliminadosDelRepositorio.forEach(c::agregarHechoSiCumpleCriterio);
                    }else{
                        todosLosHechosNoEliminadosDelRepositorioNuevosOModificados.forEach(c::agregarHechoSiCumpleCriterio);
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