package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.contenidoMultimedia.TipoContenidoMultimediaTransformer;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.IDTransformer;
import dds.ar.utn.agregador.models.entities.hechos.datos.HechoData;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.MetaInfo;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.IHechoForColeccionService;
import dds.ar.utn.agregador.services.IHechoForSchedulerService;
import dds.ar.utn.agregador.services.IHechoForSolicitudService;
import dds.ar.utn.agregador.services.IHechoService;
import dds.ar.utn.agregador.services.serviciosSegunOrigen.IServiceSegunOrigen;
import dds.ar.utn.agregador.services.serviciosSegunOrigen.impl.ServiceDinamicos;
import dds.ar.utn.agregador.services.serviciosSegunOrigen.impl.ServiceEstaticos;
import dds.ar.utn.agregador.services.serviciosSegunOrigen.impl.ServiceManuales;
import dds.ar.utn.agregador.services.serviciosSegunOrigen.impl.ServiceProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class HechoService implements IHechoService, IHechoForColeccionService , IHechoForSolicitudService, IHechoForSchedulerService {

    @Autowired
    private IHechoRepository hechoRepository;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    private final Map<Origen, IServiceSegunOrigen> serviciosSegunOrigen;

    private final AtomicLong manualIdGenerator = new AtomicLong(0);

    public HechoService(WebClient.Builder clientBuilder,
                        @Value("${fuenteEstatica.port}") int fuenteEstaticaPort,
                        @Value("${fuenteDinamica.port}") int fuenteDinamicaPort,
                        @Value("${fuenteProxy.port}") int fuenteProxyPort) {
        serviciosSegunOrigen = new HashMap<>();
        serviciosSegunOrigen.put(Origen.FuenteEstatica, new ServiceEstaticos(clientBuilder.baseUrl("http://localhost:" + fuenteEstaticaPort).build(), hechoRepository, categoriaRepository));
        serviciosSegunOrigen.put(Origen.FuenteDinamica, new ServiceDinamicos(clientBuilder.baseUrl("http://localhost:" + fuenteDinamicaPort).build(), hechoRepository, categoriaRepository));
        serviciosSegunOrigen.put(Origen.FuenteProxy, new ServiceProxy(clientBuilder.baseUrl("http://localhost:" + fuenteProxyPort).build(), categoriaRepository));
        serviciosSegunOrigen.put(Origen.Manual, new ServiceManuales(hechoRepository));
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
        return Flux.just(serviciosSegunOrigen.get(Origen.FuenteEstatica), serviciosSegunOrigen.get(Origen.FuenteDinamica))
                .flatMap(IServiceSegunOrigen::obtenerTodosLosHechosEnTiempoReal)
                .flatMap(listaDeHechos -> {
                    listaDeHechos.forEach(hechoRepository::save);
                    //todo loggeamos que se guardaron todos
                    return Mono.empty();
                })
                .onErrorResume(e -> {
                    //todo loggeamos la operacion
                    return Mono.empty();
                })
                .then();
    }

    @Override
    public HechoOutputDTO buscarHechoDTOPorIdAlfanumerico(String idAlfanumerico) {//recibe un id como string y no como idHecho porque solo se pueden recibir DTOS
        //obtiene un id alfanumerico y devuelve el hechoDTO segun su origen
        //si el origen es d o e, lo busca del repo
        //si el origen es p, lo busca de la fuente
        IdHecho idHecho = IDTransformer.transformID(idAlfanumerico);
        Hecho hecho = serviciosSegunOrigen.get(idHecho.getOrigen()).obtenerHechoByIdHecho(idHecho);
        if (hecho == null)
            throw new HechoInvalidoException("No existe este hecho");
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
    public Hecho buscarHechoPorIdHecho(IdHecho idHecho) {
        Hecho hecho = serviciosSegunOrigen.get(idHecho.getOrigen()).obtenerHechoByIdHecho(idHecho);
        if (hecho == null)
            throw new HechoInvalidoException("No existe este hecho");
        return hecho;
    }

    @Override
    public void marcarEliminadoPorIdHecho(IdHecho idHecho) {
        serviciosSegunOrigen.get(idHecho.getOrigen()).marcarEliminadoPorIdHecho(idHecho);
    }


    // (!)(!)(!)(!)(!) REPETICIONES DE LOGICA:
    // buscarHechoDTOPorIdAlfanumerico y buscarHechoPorId repiten logica, pero es que no quiero que metodos de interfaces distintas tengan que ver
    // buscarTodosLosHechosDTOActuales y buscarTodosLosHechosActuales repiten logica, pero es que no quiero que metodos de interfaces distintas tengan que ver
}