package dds.ar.utn.agregador.services.hechos.impl;

import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;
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
import dds.ar.utn.agregador.services.hechos.IHechoServiceForEstadisticasController;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForHechoScheduler;
import dds.ar.utn.agregador.utils.INormalizador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.beans.factory.annotation.Value;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;



@Service
public class HechoService implements IHechoService, IHechoServiceForHechoScheduler, IHechoServiceForConsensoScheduler, IHechoServiceForEstadisticasController {

    @Autowired
    private IHechoRepository hechoRepository;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IFuenteRepository fuenteRepository;

    @Autowired
    private INormalizador normalizador;


    private final ProcesoDeConsenso procesoDeConsenso;

    public HechoService(
                        @Value("${fuenteEstatica.url}") String fuenteEstaticaUrl,
                        @Value("${fuenteDinamica.url}") String fuenteDinamicaUrl,
                        @Value("${fuenteProxy.url}") String fuenteProxyUrl) {
        procesoDeConsenso = new ProcesoDeConsenso();

        Fuente fuenteEstatica = Fuente.of(fuenteEstaticaUrl,TipoDeFuente.ESTATICA);
        fuenteRepository.save(fuenteEstatica);

        Fuente fuenteDinamica = Fuente.of(fuenteDinamicaUrl,TipoDeFuente.DINAMICA);
        fuenteRepository.save(fuenteDinamica);

        Fuente fuenteProxy = Fuente.of(fuenteProxyUrl,TipoDeFuente.PROXY);
        fuenteRepository.save(fuenteProxy);

    }

    @Override
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO) {
        Hecho hecho = hechoRepository.findHechoById(id);
        if (hecho == null)
            throw new HechoInvalidoException(String.format("No se puede etiquetar el hecho %s ", id));

        hecho.agregarEtiqueta(Etiqueta.of(etiquetaOutputDTO.getNombre()));
        hecho.setUltimaFechaActualizacion(LocalDateTime.now()); //se debe poner porque es necesario para saber si se recalcula ent odas las colecciones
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
                    hecho.setUltimaFechaActualizacion(LocalDateTime.now());
                }else{
                    hecho.setEliminado(Boolean.FALSE);
                    hecho.setEtiquetas(new HashSet<>());
                    hecho.setConsensos(new HashSet<>());
                    hecho.setUltimaFechaActualizacion(LocalDateTime.now());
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
            hecho = fuente.pedirHechoMetamapa(id,normalizador);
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
    public Set<HechoOutputDTO> buscarTodosLosHechosActuales() {

        //BUSCAR TODOS LOS HECHOS DEL REPO Y PEDIR A TODAS LAS FUENTES PROXY LOS HECHOS METAMAPA
        Set<Hecho> hechosInternos = hechoRepository.findByEliminado(Boolean.FALSE);

        List<Fuente> fuentesProxy = fuenteRepository.findByTipo(TipoDeFuente.PROXY);

        Set<Hecho> hechosExternos = fuentesProxy.stream()
                .filter(Objects::nonNull) // Filtra fuentes nulas
                .flatMap(fuente -> {
                    Set<Hecho> hechos = fuente.pedirHechosMetamapa(normalizador,null,null); // Llamar una sola vez
                    return hechos != null ? hechos.stream() : Stream.empty();
                })
                .collect(Collectors.toSet());

        Set<Hecho> todosLosHechos = new HashSet<>(hechosInternos); // Copia el primer set
        todosLosHechos.addAll(hechosExternos); // Agrega todos los elementos del segundo set


        return todosLosHechos.stream().map(HechoOutputDTO::of).collect(Collectors.toSet());

    }

    @Override
    public Void actualizarConsensos() {

        List<Fuente> fuentes = fuenteRepository.findAll();

        Set<Hecho> hechos = hechoRepository.findByEliminado(Boolean.FALSE);

        hechos = hechos.stream().filter(hecho -> Duration.between(hecho.getUltimaFechaActualizacion(),LocalDateTime.now()).toHours()<1).collect(Collectors.toSet());
        //chequea si para cada hecho se debe aplicar el algoritmo de consenso

        hechos.forEach(hecho -> {
            procesoDeConsenso.aplicarAlgoritmos(hecho, fuentes);
        });

        hechoRepository.saveAll(hechos);

        return null;
    }


    @Override
    public List<HechoEstadisticasDTO> informarHechos(String fechaLimiteActualizacion) {

        LocalDateTime fecha = LocalDateTime.parse(fechaLimiteActualizacion, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss"));

        Set<Hecho> hechosInternos = hechoRepository.findByUltimaFechaActualizacionAfter(fecha);

        List<Fuente> fuentesProxy = fuenteRepository.findByTipo(TipoDeFuente.PROXY);

        Set<Hecho> hechosExternos = fuentesProxy.stream()
                .filter(Objects::nonNull) // Filtra fuentes nulas
                .flatMap(fuente -> {
                    Set<Hecho> hechos = fuente.pedirHechosMetamapaActualizados(fechaLimiteActualizacion,normalizador); // Llamar una sola vez
                    return hechos != null ? hechos.stream() : Stream.empty();
                })
                .collect(Collectors.toSet());

        Set<Hecho> todosLosHechos = new HashSet<>(hechosInternos); // Copia el primer set
        todosLosHechos.addAll(hechosExternos); // Agrega todos los elementos del segundo set


        return todosLosHechos.stream().map(HechoEstadisticasDTO::of).toList();

    }
}