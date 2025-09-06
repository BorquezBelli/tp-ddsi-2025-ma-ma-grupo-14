package dds.ar.utn.agregador.services.hechos.impl;

import dds.ar.utn.agregador.models.dto.externals.outputs.ConsensoEvaluado;
import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;

import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.ProcesoDeConsenso;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;
import dds.ar.utn.agregador.models.exceptions.FuenteNoExisteException;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import dds.ar.utn.agregador.models.repositories.IFuenteRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.hechos.IHechoService;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForConsensoScheduler;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForHechoScheduler;
import dds.ar.utn.agregador.utils.INormalizador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.beans.factory.annotation.Value;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;


@Service
public class HechoService implements IHechoService, IHechoServiceForHechoScheduler, IHechoServiceForConsensoScheduler {

    @Autowired
    private IHechoRepository hechoRepository;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IFuenteRepository fuenteRepository;

    // seria:
    //intenta recuperar las fuentes, si no podes, si es null, levantalas del archivo y guardalas en en el repo

    @Autowired
    private INormalizador normalizador;

    private final ProcesoDeConsenso procesoDeConsenso;

    public HechoService(WebClient.Builder clientBuilder,
                        @Value("${fuenteEstatica.port}") int fuenteEstaticaPort,
                        @Value("${fuenteDinamica.port}") int fuenteDinamicaPort,
                        @Value("${fuenteProxy.port}") int fuenteProxyPort) {
        procesoDeConsenso = new ProcesoDeConsenso();
    }

    @Override
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO) {
        Hecho hecho = hechoRepository.findHechoById(id);
        if (hecho == null)
            throw new HechoInvalidoException(String.format("No se puede etiquetar el hecho %s ", id));

        hecho.agregarEtiqueta(Etiqueta.of(etiquetaOutputDTO.getNombre()));
        hechoRepository.save(hecho);
    }


    @Override
    public Void actualizarRepositorio() {

        List <Fuente> fuentes = fuenteRepository.findAll();
        //Pedir los hechos actualizables a las fuentes, por cada uno hacer un save

        fuentes.forEach(fuente -> {
            Set<Hecho> hechos =  fuente.pedirHechosActualizables(normalizador);

            hechos.forEach(hecho -> {
                Hecho hechoOriginal = hechoRepository.findHechoById(hecho.getId());
                if(hechoOriginal!=null){
                    //EL HECHO YA EXISTE, COPIO SU INFORMACION
                    hecho.setEliminado(hechoOriginal.getEliminado());
                    hecho.setEtiquetas(hechoOriginal.getEtiquetas());
                    hecho.setConsensos(hechoOriginal.getConsensos());
                    hecho.setDebeRecalcularseEnTodasLasColecciones(Boolean.TRUE);
                    hecho.setDebeRecalcularseConsensos(Boolean.TRUE);
                }else{
                    hecho.setEliminado(Boolean.FALSE);
                    hecho.setEtiquetas(new HashSet<>());
                    hecho.setConsensos(new HashSet<>());
                    hecho.setDebeRecalcularseEnTodasLasColecciones(Boolean.TRUE);
                    hecho.setDebeRecalcularseConsensos(Boolean.TRUE);
                }
            });
            hechoRepository.saveAll(hechos);

        });

        return null;
    }

    @Override
    public HechoOutputDTO buscarHechoDTOPorId(String id,Long idFuenteProxy) {
        Hecho hecho = null;
        if(idFuenteProxy != null){
            Fuente fuente = fuenteRepository.findFuenteById(idFuenteProxy);
            if(fuente == null)
                throw new FuenteNoExisteException(String.format("No existe la fuente de id %d ", idFuenteProxy));
            hecho = fuente.pedirHechoMetamapa(id);
            if(hecho == null)
                throw new HechoInvalidoException(String.format("No existe el hecho de id %s en la fuente %d ",id,idFuenteProxy));
        }else{
            hecho = hechoRepository.findHechoById(id);
            if(hecho == null)
                throw new HechoInvalidoException(String.format("No existe el hecho de id %s",id));
        }
        return HechoOutputDTO.of(hecho);
    }


    @Override
    public Set<HechoOutputDTO> buscarTodosLosHechosDTOActuales() {

        //BUSCAR TODOS LOS HECHOS DEL REPO Y PEDIR A TODAS LAS FUENTES PROXY LOS HECHOS METAMAPA
        Set<Hecho> hechosInternos = hechoRepository.findByEliminado(Boolean.FALSE);

        List<Fuente> fuentesProxy = fuenteRepository.findByTipo(TipoDeFuente.PROXY);

        Set<Hecho> hechosExternos = fuentesProxy.stream()
                .filter(Objects::nonNull) // Filtra fuentes nulas
                .flatMap(fuente -> {
                    Set<Hecho> hechos = fuente.pedirHechosMetamapa(); // Llamar una sola vez
                    return hechos != null ? hechos.stream() : Stream.empty();
                })
                .collect(Collectors.toSet());

        Set<Hecho> todosLosHechos = new HashSet<>(hechosInternos); // Copia el primer set
        todosLosHechos.addAll(hechosExternos); // Agrega todos los elementos del segundo set


        return todosLosHechos.stream().map(HechoOutputDTO::of).collect(Collectors.toSet());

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


}