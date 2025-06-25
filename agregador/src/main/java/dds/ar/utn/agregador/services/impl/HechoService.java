package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.externals.outputs.ConsensoEvaluado;
import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.IAlgoritmoDeConsenso;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.InformacionDeId;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.tipoContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.origenes.Origen;
import dds.ar.utn.agregador.models.entities.origenes.TipoDeOrigen;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import dds.ar.utn.agregador.models.repositories.IAlgoritmoDeConsensoRepository;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import dds.ar.utn.agregador.models.repositories.IFuenteRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.models.repositories.impl.OrigenRepository;
import dds.ar.utn.agregador.services.*;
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

    private final AtomicLong manualIdGenerator = new AtomicLong(1);

    @Autowired
    private IFuenteRepository fuenteRepository;

    @Autowired
    private IAlgoritmoDeConsensoRepository algoritmoDeConsensoRepository;
    @Autowired
    private OrigenRepository origenRepository;


    public HechoService(WebClient.Builder clientBuilder,
                        @Value("${fuenteEstatica.port}") int fuenteEstaticaPort,
                        @Value("${fuenteDinamica.port}") int fuenteDinamicaPort,
                        @Value("${fuenteProxy.port}") int fuenteProxyPort) {
    }

    @Override
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO) {
        Hecho hecho = hechoRepository.findById(id);
        if (hecho == null)
            throw new HechoInvalidoException(String.format("No se puede etiquetar el hecho %s ", id));
        if (hecho.getOrigen().getTipo() != TipoDeOrigen.CONTRIBUYENTE)
            throw new HechoInvalidoException( String.format("No se puede etiquetar el hecho %s porque es de tipo %s ", id ,hecho.getOrigen().getTipo().toString()));

        hecho.agregarEtiqueta(Etiqueta.of(etiquetaOutputDTO.getNombre(), etiquetaOutputDTO.getDescripcion()));
        hechoRepository.save(hecho);
    }

    @Override
    public HechoOutputDTO crearHechoManualmente(HechoInputDTO hechoInputDTO) {

        Long generatedId = manualIdGenerator.incrementAndGet();

        Origen origenManual = origenRepository.findById("manual");

        if (origenManual==null) {
            origenManual =  Origen.of("Origen Manual","manual",TipoDeOrigen.MANUAL,null);
            origenRepository.save(origenManual);
        }

        Hecho hecho = Hecho.of(
                hechoInputDTO.getTitulo(),
                hechoInputDTO.getDescripcion(),
                categoriaRepository.findByNameAndSaveIfNotExist(hechoInputDTO.getCategoria()),
                Ubicacion.of(hechoInputDTO.getLatitud(),hechoInputDTO.getLongitud()),
                LocalDate.parse(hechoInputDTO.getFecha(),DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                ContenidoMultimedia.of(tipoContenidoMultimedia.valueOf(hechoInputDTO.getTipoContenidoMultimedia()),hechoInputDTO.getPath()),
                LocalDateTime.parse(hechoInputDTO.getFecha(),DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                origenManual
        );

        hecho.setId(String.format("%s-%d",hecho.getOrigen().getId(),generatedId));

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
    public Mono<List<HechoOutputDTO>> buscarTodosLosHechosDTOActuales() {
        Mono<List<Hecho>> hechosPersistidosMono = obtenerHechosPersistidos();
        Mono<List<Hecho>> hechosNoPersistidosMono = obtenerHechosNoPersistidos();

        return Flux.concat(
                        hechosPersistidosMono.flatMapMany(Flux::fromIterable),
                        hechosNoPersistidosMono.flatMapMany(Flux::fromIterable)
                )
                .map(HechoOutputDTO::of)
                .collectList();
    }

    public Mono<List<Hecho>> obtenerHechosPersistidos() {
        return Mono.just(hechoRepository.findByEliminado(false));
    }
    public Mono<List<Hecho>> obtenerHechosNoPersistidos(){
        return Flux.fromIterable(fuenteRepository.findByTipoDeFuente(TipoDeFuente.PROXY))
                .flatMap(fuente ->
                        Mono.justOrEmpty(fuente.obtenerHechosPorTipoDeOrigen(TipoDeOrigen.METAMAPA))
                                .flatMapMany(Flux::fromIterable)
                                .switchIfEmpty(Flux.empty()))
                .collectList();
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

    @Override
    public Mono<Void> actualizarConsensos() {
        List<Hecho> hechosPersistidos = hechoRepository.findByEliminado(false);

        List<Fuente> fuentesProxy = fuenteRepository.findByTipoDeFuente(TipoDeFuente.PROXY);

        List<IAlgoritmoDeConsenso> algoritmos = algoritmoDeConsensoRepository.findAll();

        Flux<Hecho> flujoHechos = Flux.fromIterable(hechosPersistidos)
                .flatMap(hecho -> {
                    algoritmos.forEach(unAlgoritmo -> unAlgoritmo.algoritmo(hecho));
                    hechoRepository.save(hecho);
                    return Mono.just(hecho);
                });

        Flux<Fuente> flujoFuentes = Flux.fromIterable(fuentesProxy)
                .flatMap(fuente -> {
                    List<Hecho> hechosMetamapa = fuente.obtenerHechosPorTipoDeOrigen(TipoDeOrigen.METAMAPA);

                    return Flux.fromIterable(hechosMetamapa)// Procesar hechosMetamapa en paralelo con un nuevo Flux
                            .flatMap(hechoMetamapa -> {
                                algoritmos.forEach(unAlgoritmo -> unAlgoritmo.algoritmo(hechoMetamapa));
                                return Mono.just(ConsensoEvaluado.of(hechoMetamapa));
                            })
                            .collectList()//transormo Flux<Resultado> en Mono<List<Resultado>>
                            .map(resultados -> {
                                fuente.enviarResultadosDeEvaluacionDeConsenso(resultados);
                                return fuente;
                            });
                });

        return Flux.merge(flujoHechos, flujoFuentes)
                .then()
                .onErrorResume(e -> {
                    // TODO: Loggear la operación
                    System.err.println("Error procesando flujos: " + e.getMessage());
                    return Mono.empty();
                });

    }


}