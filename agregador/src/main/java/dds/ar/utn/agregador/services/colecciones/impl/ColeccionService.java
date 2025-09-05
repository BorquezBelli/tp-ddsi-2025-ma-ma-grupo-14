package dds.ar.utn.agregador.services.colecciones.impl;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarColeccionOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.*;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.CriterioFactory;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.IModoDeNavegacion;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Coordenada;
import dds.ar.utn.agregador.models.exceptions.ColeccionNoExisteException;
import dds.ar.utn.agregador.models.exceptions.FuenteNoExisteException;
import dds.ar.utn.agregador.models.exceptions.ModoDeNavegacionNoEspecificadoException;
import dds.ar.utn.agregador.models.exceptions.OrigenNoExisteException;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import dds.ar.utn.agregador.models.repositories.IColeccionRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;

import dds.ar.utn.agregador.models.repositories.IFuenteRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForColeccionScheduler;
import dds.ar.utn.agregador.services.colecciones.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;


@Service
public class ColeccionService implements IColeccionService, IColeccionServiceForColeccionScheduler {

    @Autowired
    private IColeccionRepository coleccionRepository;

    @Autowired
    private IFuenteRepository fuenteRepository;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IHechoRepository hechoRepository;

    @Override
    public List<MostrarColeccionOutputDTO> findAll() {

        List<Coleccion> coleccionesPersistidas = this.coleccionRepository.findAll();
        List<Fuente> fuentesProxy = this.fuenteRepository.findByTipo(TipoDeFuente.PROXY);

        List<Coleccion> coleccionesMetamappa = fuentesProxy.stream().flatMap(f -> f.pedirColeccionesMetamappaVacias().stream()).toList();

        List<Coleccion> todasLasColecciones = new ArrayList<>(coleccionesPersistidas);

        todasLasColecciones.addAll(coleccionesMetamappa);

        return todasLasColecciones.stream().map(MostrarColeccionOutputDTO::of).toList();
    }

    @Override
    public ColeccionOutputDTO findById(String id, String idFuenteProxy) {
        Coleccion coleccion = coleccionRepository.findColeccionById(id); // todo para qué es este?
        return coleccionOutputDTO(coleccion);
    }

    @Override
    public MostrarColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO) {

        List<Criterio> criteriosDePertenencia = null;

        criteriosDePertenencia = this.obtenerCriterios(coleccionInputDTO);
        //criteriosDePertenencia puede ser nulo, porque ColeccionInputDTO puede tener todos los elementos con null
        //esto se tiene que verificar

        Coleccion coleccion = Coleccion.of(
                coleccionInputDTO.getTitulo(),
                coleccionInputDTO.getDescripcion());
        coleccion.agregarCriterios(criteriosDePertenencia);

        coleccion = coleccionRepository.save(coleccion);

        return MostrarColeccionOutputDTO.of(coleccion);

    }

    @Override
    public void eliminar(String id,Long idFuenteProxy) {

            Coleccion coleccion = null;

            if(idFuenteProxy != null) {
                Fuente fuenteProxy = fuenteRepository.findFuenteById(idFuenteProxy);
                if(fuenteProxy == null) {
                    throw new FuenteNoExisteException(String.format("No existe la fuente de id %d",idFuenteProxy)); //todo crear excepcion personalizada FIJATE SI YA EXISTE CREO QUE SI
                }
                fuenteProxy.eliminarColeccionMetamapa(id);
            }else{
                coleccion = coleccionRepository.findColeccionById(id);
                if(coleccion == null) {
                    throw new ColeccionNoExisteException(String.format("No existe la colección de id %s",id)); //todo crear excepcion personalizada FIJATE SI YA EXISTE CREO QUE SI
                }
                coleccion.marcarEliminada();
                coleccionRepository.save(coleccion);//marcar como eliminada y guardar
            }
    }

    @Override
    public List<HechoOutputDTO> navegarColeccion(String handle, String codigoDeModoDeNavegacion, CriteriosInputDTO criteriosInputDTO) {

        List<Criterio> criteriosFiltro = this.obtenerCriterios(criteriosInputDTO);

        Coleccion coleccion = coleccionRepository.findByHandle(handle);

        if(coleccion == null)
            throw new ColeccionNoExisteException("La coleccion con el handle " + handle + " no existe.");


        if (codigoDeModoDeNavegacion == null)
            throw new ModoDeNavegacionNoEspecificadoException("El modo de navegación no fue especificado");

        IModoDeNavegacion modoDeNavegacion = ModoDeNavegacion.valueOf(codigoDeModoDeNavegacion).crearModo();

        List<Hecho> listaDeHechos = modoDeNavegacion.obtenerHechosAcordeAModo(coleccion,criteriosFiltro);

        //todo hacer el filtrado acorde a las fuentes
        //todo no trabajar con arrays, trabajar con list

        return listaDeHechos.stream().map(HechoOutputDTO::of).toList();
    }

    @Override
    public Boolean establecerCriteriosDePertenencia(String handle, CriteriosInputDTO criteriosInputDTO) {

        List<Criterio> criterios = this.obtenerCriterios(criteriosInputDTO);

        Coleccion coleccion = coleccionRepository.findByHandle(handle);
        if(coleccion == null)
            throw new ColeccionNoExisteException("La coleccion con el handle " + handle + " no existe.");
        coleccion.agregarCriterios(criterios);
        return true;
    }

    @Override
    public void agregarConsenso(String handle, String idConsenso) {
        try {
            Consenso consenso = Consenso.valueOf(idConsenso.toUpperCase());
            Coleccion coleccion = coleccionRepository.findByHandle(handle);
            if(coleccion==null)
                return;
            coleccion.agregarConsenso(consenso);
            coleccionRepository.save(coleccion);
        } catch (IllegalArgumentException e) {
            return;
        }
    }

    @Override
    public void quitarConsenso(String handle, String idConsenso) {
        try {
            Consenso consenso = Consenso.valueOf(idConsenso.toUpperCase());
            Coleccion coleccion = coleccionRepository.findByHandle(handle);
            if(coleccion==null)
                throw new ColeccionNoExisteException("La Coleccion con el handle " + handle + " no existe.");
            coleccion.quitarConsenso(consenso);
            coleccionRepository.save(coleccion);
        } catch ( IllegalArgumentException | ColeccionNoExisteException e) {
            return;
        }
    }

    @Override
    public void agregarOrigen(String handle, String idOrigen) {
        try {
            Origen origen = origenRepository.findById(idOrigen);
            if(origen==null)
                throw new OrigenNoExisteException("La origen con el id " + idOrigen + " no existe.");
            Coleccion coleccion = coleccionRepository.findByHandle(handle);
            if(coleccion==null)
                throw new ColeccionNoExisteException("La Coleccion con el handle " + handle + " no existe.");
            coleccion.agregarOrigen(origen);
            coleccionRepository.save(coleccion);
        } catch (OrigenNoExisteException | ColeccionNoExisteException e ) {
            return;
        }
    }

    @Override
    public void quitarOrigen(String handle, String idOrigen) {
        try {
            Origen origen = origenRepository.findById(idOrigen);
            if(origen==null)
                throw new OrigenNoExisteException("La origen con el id " + idOrigen + " no existe.");
            Coleccion coleccion = coleccionRepository.findByHandle(handle);
            if(coleccion==null)
                throw new ColeccionNoExisteException("La Coleccion con el handle " + handle + " no existe.");
            coleccion.quitarOrigen(origen);
            coleccionRepository.save(coleccion);
        } catch (OrigenNoExisteException | ColeccionNoExisteException e ) {
            return;
        }
    }

    private List<Criterio> obtenerCriterios(ColeccionInputDTO criteriosInputDTO){

        List<Criterio> criterios = new ArrayList<Criterio>();
        //todo modificar despues de la entrega
        String titulo = criteriosInputDTO.getTitulo();
        String nombreCategoria = criteriosInputDTO.getCategoria();
        String descripcion = criteriosInputDTO.getDescripcion();
        Set<String> etiquetas = criteriosInputDTO.getEtiquetas();
        String fechaAcontecimientoDesde =criteriosInputDTO.getFechaAcontecimientoDesde();
        String fechaAcontecimientoHasta = criteriosInputDTO.getFechaAcontecimientoHasta();
        String fechaReporteDesde = criteriosInputDTO.getFechaReporteDesde();
        String fechaReporteHasta= criteriosInputDTO.getFechaReporteHasta();
        Double latitud = criteriosInputDTO.getLatitud();
        Double longitud = criteriosInputDTO.getLongitud();

        if(titulo!=null)
            criterios.add(CriterioFactory.crearCriterioTitulo(titulo));

        if(nombreCategoria!=null){
            Categoria categoria = categoriaRepository.findByNameAndSaveIfNotExist(nombreCategoria);
            criterios.add(CriterioFactory.crearCriterioCategoria(categoria));
        }
        if(descripcion!=null)
            criterios.add(CriterioFactory.crearCriterioDescripcion(descripcion));

        if(etiquetas != null){
            for(String nombreEtiqueta : criteriosInputDTO.getEtiquetas()){
                Etiqueta etiqueta = Etiqueta.of(nombreEtiqueta);
                criterios.add(CriterioFactory.crearCriterioEtiqueta(etiqueta));
            }
        }
        if(latitud!=null)//no necesito verificar los 2, ya se que si esta uno, esta el otro
            criterios.add(CriterioFactory.crearCriterioUbicacion(Coordenada.of(latitud,longitud)));

        if(fechaAcontecimientoDesde!=null)
            criterios.add(CriterioFactory.crearCriterioFechaAcontecimientoDesde(LocalDate.parse(fechaAcontecimientoDesde, DateTimeFormatter.ofPattern("yyyy-MM-dd"))));

        if(fechaAcontecimientoHasta!=null)
            criterios.add(CriterioFactory.crearCriterioFechaAcontecimientoHasta(LocalDate.parse(fechaAcontecimientoHasta, DateTimeFormatter.ofPattern("yyyy-MM-dd"))));

        if(fechaReporteDesde!=null)
            criterios.add(CriterioFactory.crearCriterioFechaReporteDesde(LocalDateTime.parse(fechaReporteDesde, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss"))));

        if(fechaReporteHasta!=null)
            criterios.add(CriterioFactory.crearCriterioFechaReporteHasta(LocalDateTime.parse(fechaReporteHasta, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss"))));


        return criterios;
    }

    @Override
    public Mono<Void> actualizarColecciones() {
        List<Coleccion> colecciones = coleccionRepository.findAll();
        List<Hecho> todosLosHechosNoEliminadosDelRepositorio= hechoRepository.findByEliminado(false);
        List<Hecho> todosLosHechosNoEliminadosDelRepositorioNuevosOModificados = todosLosHechosNoEliminadosDelRepositorio.stream().filter(Hecho::modificadoEnAgregador).toList();

        return Flux.fromStream(colecciones.stream())
                .flatMap(c->{
                    if(c.debeRecalcularPorCompleto()){
                        c.vaciar();
                        c.calcularHechos(todosLosHechosNoEliminadosDelRepositorio);
                        coleccionRepository.save(c);
                    }else{
                        c.calcularHechos(todosLosHechosNoEliminadosDelRepositorioNuevosOModificados);
                        coleccionRepository.save(c);
                    }
                    return Mono.empty();
                })
                .onErrorResume(e->{
                    //todo loggeamos la operacion
                    return Mono.empty();
                })
                .then();

    }

    private ColeccionOutputDTO coleccionOutputDTO(Coleccion coleccion) {
        return ColeccionOutputDTO.of(coleccion);
    }

    public void aplicarAlgoritmos(Hecho hecho, List<Fuente>fuentes) {

        int cantidadDeFuentesQueTienenAlHechoConsensuado = (int) fuentes.stream().filter(f -> f.esConsensuado(hecho)).count();

        hecho.vaciarConsensos();

        criterios.forEach( criterio -> {criterio.aplicarCriterio(cantidadDeFuentesQueTienenAlHechoConsensuado,fuentes.size(),hecho);});
    }

}