package dds.ar.utn.agregador.services.hechos.impl;

import dds.ar.utn.agregador.models.dto.externals.outputs.ConsensoEvaluado;
import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.impl.ProcesoDeConsenso;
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
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import dds.ar.utn.agregador.models.repositories.IFuenteRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.models.repositories.impl.OrigenRepository;
import dds.ar.utn.agregador.services.hechos.IHechoService;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForConsensoScheduler;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForHechoScheduler;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForSolicitudService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class HechoService implements IHechoService, IHechoServiceForSolicitudService, IHechoServiceForHechoScheduler, IHechoServiceForConsensoScheduler {

    @Autowired
    private IHechoRepository hechoRepository;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IFuenteRepository fuenteRepository;

    @Autowired
    private OrigenRepository origenRepository;

    private final ProcesoDeConsenso procesoDeConsenso;

    private final AtomicLong manualIdGenerator = new AtomicLong(1);

    public HechoService(WebClient.Builder clientBuilder,
                        @Value("${fuenteEstatica.port}") int fuenteEstaticaPort,
                        @Value("${fuenteDinamica.port}") int fuenteDinamicaPort,
                        @Value("${fuenteProxy.port}") int fuenteProxyPort) {
        procesoDeConsenso = new ProcesoDeConsenso();
    }

    @Override
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO) {
        Hecho hecho = hechoRepository.findById(id);
        if (hecho == null)
            throw new HechoInvalidoException(String.format("No se puede etiquetar el hecho %s ", id));

        hecho.agregarEtiqueta(Etiqueta.of(etiquetaOutputDTO.getNombre()));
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
                LocalDate.parse(hechoInputDTO.getFecha(),DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                ContenidoMultimedia.of(tipoContenidoMultimedia.valueOf(hechoInputDTO.getTipoContenidoMultimedia()),hechoInputDTO.getPath()),
                LocalDateTime.parse(hechoInputDTO.getFecha(),DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss")),
                origenManual,
                new ArrayList<>(),
                hechoInputDTO.getNombreAdminsitrador()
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
                .flatMap(hechos -> {
                    hechos.forEach(
                            hecho ->{
                                Hecho hechoEnRepositorio = hechoRepository.findById(hecho.getId());
                                if (hechoEnRepositorio != null){
                                    hechoEnRepositorio.setTitulo(hecho.getTitulo());
                                    hechoEnRepositorio.setDescripcion(hecho.getDescripcion());
                                    hechoEnRepositorio.setCategoria(hecho.getCategoria());
                                    hechoEnRepositorio.setUbicacion(hecho.getUbicacion());
                                    hechoEnRepositorio.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
                                    hechoEnRepositorio.setContenidoMultimedia(hecho.getContenidoMultimedia());
                                    hechoEnRepositorio.setModificadoEnAgregador(true);
                                    hechoRepository.save(hechoEnRepositorio);
                                }else {
                                    hechoRepository.save(hecho);
                                }
                            }
                    );
                    return Mono.empty();
                })
                .onErrorResume(e -> {
                    //todo loggeamos la operacion
                    return Mono.empty();
                })
                .then();

    }

    @Override
    public HechoOutputDTO buscarHechoDTOPorId(String id) {
        Hecho hecho = this.buscarHecho(id);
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

    private Mono<List<Hecho>> obtenerHechosPersistidos() {
        return Mono.just(hechoRepository.findByEliminado(false));
    }

    private Mono<List<Hecho>> obtenerHechosNoPersistidos(){

        return Flux.fromIterable(fuenteRepository.findByTipoDeFuente(TipoDeFuente.PROXY))
                .flatMap(fuente ->
                        Mono.justOrEmpty(fuente.obtenerHechosPorTipoDeOrigen(TipoDeOrigen.METAMAPA))
                                .flatMapMany(Flux::fromIterable)
                                .switchIfEmpty(Flux.empty())
                )
                .collectList();

        //¿por que no lo siguiente?
        /*
        return Flux.fromIterable(fuenteRepository.findByTipoDeFuente(TipoDeFuente.PROXY))
                .map(fuente -> fuente.obtenerHechosPorTipoDeOrigen(TipoDeOrigen.METAMAPA))
                .collectList()
                .map(listaDeListas -> listaDeListas.stream().flatMap(List::stream).toList());

         */
    }

    @Override
    public boolean existeHecho(String id) {
        try{
            this.buscarHecho(id);
            return true;
        }catch (HechoInvalidoException e){
            return false;
        }
    }

    @Override
    public void marcarEliminadoPorId(String id) {
        InformacionDeId informacionDeId = InformacionDeId.of(id);
        Fuente fuente = fuenteRepository.findById(informacionDeId.getIdDeFuenteEnAgregador());

        Hecho hecho = hechoRepository.findById(id);

        if(hecho != null ){
            hecho.setEliminado(true);
            hecho.setModificadoEnAgregador(true);
            hechoRepository.save(hecho);
        }

        fuente.eliminarHecho(informacionDeId.getIdDeHechoEnFuente());
    }

    @Override
    public Mono<Void> actualizarConsensos() {
        List<Fuente> todasLasFuentes = fuenteRepository.findAll();
        List<Fuente> fuentesProxy = fuenteRepository.findByTipoDeFuente(TipoDeFuente.PROXY);
        Flux<Hecho> flujoDeHechosPersistidos = this.obtenerHechosPersistidos().flatMapMany(Flux::fromIterable)
                .flatMap(hecho -> {
                   procesoDeConsenso.aplicarAlgoritmos(hecho,todasLasFuentes);
                   hechoRepository.save(hecho);
                   return Mono.just(hecho);
                });

        Flux<Fuente> flujoFuentesProxy = Flux.fromIterable(fuentesProxy)
                .flatMap(fuente -> {
                    List<Hecho> hechosMetamapa = fuente.obtenerHechosPorTipoDeOrigen(TipoDeOrigen.METAMAPA);
                    return Flux.fromIterable(hechosMetamapa)// Procesar hechosMetamapa en paralelo con un nuevo Flux
                            .flatMap(hechoMetamapa -> {
                                procesoDeConsenso.aplicarAlgoritmos(hechoMetamapa,todasLasFuentes);
                                return Mono.just(ConsensoEvaluado.of(hechoMetamapa));
                            })
                            .collectList()//transformo Flux<Resultado> en Mono<List<Resultado>>
                            .map(resultados -> {
                                fuente.enviarResultadosDeEvaluacionDeConsenso(resultados);
                                return fuente;
                            });
                });

        return Flux.merge(flujoDeHechosPersistidos, flujoFuentesProxy)
                .then()
                .onErrorResume(e -> {
                    //todo loggear la operacion
                    System.err.println("Error procesando flujos: " + e.getMessage());
                    return Mono.empty();
                });

    }

    private Hecho buscarHecho(String id){
        InformacionDeId informacionDeId= InformacionDeId.of(id);

        Hecho hecho = hechoRepository.findById(id);

        if(hecho == null ){
            Fuente fuente = fuenteRepository.findById(informacionDeId.getIdDeFuenteEnAgregador());
            if(fuente == null)
                throw new HechoInvalidoException("No hay ninguna fuente a la que pueda pertenecer ese hecho");

            hecho = fuente.obtenerHechoPorId(informacionDeId.getIdDeHechoEnFuente());
        }

        if (hecho == null)
            throw new HechoInvalidoException("No existe este hecho");

        if (!hecho.getEliminado())
            throw new HechoInvalidoException("Hecho eliminado");

        return hecho;
    }

}