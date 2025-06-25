package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.InformacionDeId;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.TipoContenidoMultimediaTransformer;
import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.models.repositories.impl.FuenteRepository;
import dds.ar.utn.agregador.services.*;
import dds.ar.utn.agregador.services.serviciosSegunOrigen.IServiceSegunOrigen;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class HechoService implements IHechoService, IHechoForColeccionService , IHechoServiceForSolicitudService, IHechoServiceForHechoScheduler,IHechoServiceForConsensoScheduler {

    @Autowired
    private IHechoRepository hechoRepository;

    @Autowired
    private IFuenteServiceForHechoService fuenteService;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    private final AtomicLong manualIdGenerator = new AtomicLong(0);
    @Autowired
    private FuenteRepository fuenteRepository;

    public HechoService(WebClient.Builder clientBuilder,
                        @Value("${fuenteEstatica.port}") int fuenteEstaticaPort,
                        @Value("${fuenteDinamica.port}") int fuenteDinamicaPort,
                        @Value("${fuenteProxy.port}") int fuenteProxyPort) {
    }

    @Override
    public void etiquetar(String idAlfanumerico, EtiquetaInputDTO etiquetaOutputDTO) {
        //todo que nos dijo eze sobre etiquetar hechos proxy?
        Hecho hecho = hechoRepository.findById(IDTransformer.transformID(idAlfanumerico));
        if (hecho == null) {
            throw new HechoInvalidoException(String.format("No se puede etiquetar el hecho %s ", idAlfanumerico));
        }
        hecho.agregarEtiqueta(Etiqueta.of(etiquetaOutputDTO.getNombre(), etiquetaOutputDTO.getDescripcion()));
        hechoRepository.save(hecho);
    }

    @Override
    public HechoOutputDTO crearHechoManualmente(HechoInputDTO hechoInputDTO) {
        Long id = manualIdGenerator.incrementAndGet();
        HechoData data = HechoData.of(
                hechoInputDTO.getTitulo(),
                hechoInputDTO.getDescripcion(),
                categoriaRepository.findByNameAndSaveIfNotExist(hechoInputDTO.getCategoria()),
                Ubicacion.of(hechoInputDTO.getLatitud(), hechoInputDTO.getLongitud()),
                LocalDate.parse(hechoInputDTO.getFecha(), DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                ContenidoMultimedia.of(TipoContenidoMultimediaTransformer.transform(hechoInputDTO.getTipoContenidoMultimedia()), hechoInputDTO.getPath())
        );
        MetaInfo metaData = MetaInfo.of(IdHecho.of(Origen.Manual, id), LocalDateTime.now());
        Hecho hecho = Hecho.of(data, metaData);//crear nuevo hecho manual a partir del dto
        hechoRepository.save(hecho);
        return HechoOutputDTO.of(hecho);
    }

    @Override
    public Mono<Void> actualizarRepositorio() { //esta bien que devuelva mono porque lo usa un scheduler

        List<Fuente> fuentes = fuenteRepository.findAll();

        return Flux.fromIterable(fuentes)
                .flatMap(Fuente::obtenerHechosActualizables)
                .flatMap(hechos -> {hechos.forEach(hecho -> hechoRepository.save(hecho));return Mono.empty();}) //todo preguntar si esto esta bien, o sea, dos tacticas, buscamos en repo, modificamos y hacemos safe, o directamente hacemos safe, ¿que funciona con las BD?
                .onErrorResume(e -> {
                    //todo loggeamos la operacion
                    return Mono.empty();
                })
                .then();

    }

    @Override
    public HechoOutputDTO buscarHechoDTOPorId(String id) {

        InformacionDeId informacionDeId;

        informacionDeId = InformacionDeId.of(id); //todo quien catchea la posible excepcion?

        Hecho hecho = hechoRepository.findById(id);

        if(hecho == null ){
            Fuente fuente = fuenteService.findFuenteById(informacionDeId.getIdDeFuenteEnAgregador());
            hecho = fuente.obtenerHechoPorId(informacionDeId.getIdDeHechoEnFuente());
        }

        if (hecho == null)
            throw new HechoInvalidoException("No existe este hecho");

        if (!hecho.getEliminado())
            throw new HechoInvalidoException("Hecho eliminado");

        return HechoOutputDTO.of(hecho);
    }


    @Override
    public Mono<List<HechoOutputDTO>> buscarTodosLosHechosDTOActuales() {//esta bien que devuelva mono porque lo recibe el controller
        //obtiene dtos de los hechos no eliminados del repo y del servicio proxy
        return serviciosSegunOrigen.get(Origen.FuenteProxy)
                .obtenerTodosLosHechosEnTiempoReal()
                .map(listaDeHechosProxy -> {
                    List<Hecho> allHechos = hechoRepository.findByEliminado(false);//estaticos, dinamicos y manuales
                    allHechos.addAll(listaDeHechosProxy);
                    return allHechos.stream().map(HechoOutputDTO::of).toList();
                });
    }

    //--------------------------IHechoForColeccionService----------------------------------------------------------------------------

    @Override
    public Mono<List<Hecho>> buscarTodosLosHechosActuales() {//este metodo obtiene todos los hechos NO eliminados actuales
        //se trae los hechos de proxy y los del repo no eliminados
        //cuando lo ocupa el controller esta bien que devuelva mono
        //cuando lo ocupa el controller de colecciones, usa .block() para esperar a si o si recibir los hechos antes de seguir
        return serviciosSegunOrigen.get(Origen.FuenteProxy)
                .obtenerTodosLosHechosEnTiempoReal()
                .map(listaDeHechosProxy -> {
                    List<Hecho> allHechos = hechoRepository.findByEliminado(false);//estaticos, dinamicos y manuales
                    allHechos.addAll(listaDeHechosProxy);
                    return allHechos;
                });
    }

    @Override
    public List<Hecho> buscarTodosLosHechosDelRepositorioNoEliminados() {
        return hechoRepository.findByEliminado(false);
    }

    //--------------------------IHechoForSolicitudService----------------------------------------------------------------------------

    @Override
    public Hecho buscarHechoPorId(String id) {
        Hecho hecho = serviciosSegunOrigen.get(idHecho.getOrigen()).obtenerHechoByIdHecho(idHecho);
        if (hecho == null)
            throw new HechoInvalidoException("No existe este hecho");
        return hecho;
    }

    @Override
    public void marcarEliminadoPorId(String id) {
        InformacionDeId informacionDeId = InformacionDeId.of(id);
        Fuente fuente = fuenteService.findFuenteById(informacionDeId.getIdDeFuenteEnAgregador());

        Hecho hecho = hechoRepository.findById(id);

        if(hecho != null ){
            hecho.setEliminado(true);
            hecho.setUltimaModificacion(LocalDateTime.now());
            hechoRepository.save(hecho);
        }

        fuente.eliminarHecho(informacionDeId.getIdDeHechoEnFuente());
    }


    // (!)(!)(!)(!)(!) REPETICIONES DE LOGICA:
    // buscarHechoDTOPorIdAlfanumerico y buscarHechoPorId repiten logica, pero es que no quiero que metodos de interfaces distintas tengan que ver
    // buscarTodosLosHechosDTOActuales y buscarTodosLosHechosActuales repiten logica, pero es que no quiero que metodos de interfaces distintas tengan que ver
}