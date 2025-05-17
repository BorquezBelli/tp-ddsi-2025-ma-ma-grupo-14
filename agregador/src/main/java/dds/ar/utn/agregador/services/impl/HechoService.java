package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.externals.inputs.HechoInputDTOExternal;
import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.externals.inputs.ListaDeHechosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.IDGenerator;
import dds.ar.utn.agregador.models.entities.hechos.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.origen.Origen;
import dds.ar.utn.agregador.models.entities.hechos.origen.OriginTransformer;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class HechoService implements IHechoService {

    @Autowired
    private IHechoRepository hechoRepository;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    private WebClient clienteFuenteEstatica;
    private WebClient clienteFuenteDinamica;
    private WebClient clienteFuenteProxy;

    private final AtomicLong manualIdGenerator = new AtomicLong(0);


    public HechoService(WebClient.Builder clientBuilder,
                        @Value("${fuenteEstatica.port}") int fuenteEstaticaPort,
                        @Value("${fuenteDinamica.port}") int fuenteDinamicaPort,
                        @Value("${fuenteProxy.port}") int fuenteProxyPort) {
        this.clienteFuenteEstatica = clientBuilder.baseUrl("http://localhost:" + fuenteEstaticaPort).build();
        this.clienteFuenteDinamica = clientBuilder.baseUrl("http://localhost:" + fuenteDinamicaPort).build();
        this.clienteFuenteProxy = clientBuilder.baseUrl("http://localhost:" + fuenteProxyPort).build();
    }

    @Override
    public List<HechoOutputDTO> findAll() {
        return List.of();
    }

    @Override
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO) {

    }

    @Override
    public HechoOutputDTO findById(String id) {
        return null;
    }

    @Override
    public HechoOutputDTO crearManualmente(HechoInputDTO hechoInputDTO) {
       Long id = manualIdGenerator.incrementAndGet();

       //crear nuevo hecho manual a partir del dto
        //hacer save

    }

    @Override
    public void eliminar(String id) {

    }

    @Override
    public void save(Hecho hecho) {
        hechoRepository.save(hecho);
    }

    public Mono<List<HechoInputDTOExternal>> getHechosDeFuente(WebClient fuente){
        return fuente
                .get()
                .uri("/api/hechos")
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(ListaDeHechosInputDTO::getHechos);
                //ListaDeHechosInputDTO es la clase que contiene la lista, NO una lista
    }

    public List<Hecho> generarListaDeHechos(List<HechoInputDTOExternal> listaHechoInputDTOExternal){
        return listaHechoInputDTOExternal.stream().map(this::generarHecho).toList();
    }

    public Hecho generarHecho(HechoInputDTOExternal hDTO){
        Origen origen = OriginTransformer.transform(hDTO.getOrigen());
        String id = IDGenerator.generateID(hDTO.getId(),origen);

        // esta es la nueva instancia de un hecho con ese id y ese origen, como por ahora los hechos son practicamente data values, no hay problema en pisar instancias viejas
        return Hecho.of(id,hDTO.getTitulo(),hDTO.getDescripcion(),categoriaRepository.findByNombre(hDTO.getCategoria()), Ubicacion.of(hDTO.getLatitud(),hDTO.getLongitud()), LocalDate.parse(hDTO.getFecha(), DateTimeFormatter.ofPattern("yyyy-MM-dd")));

    }

    @Override
    public Mono<Void> actualizarRepositorio() {
        return Flux.just(clienteFuenteEstatica,clienteFuenteDinamica)
                .flatMap(this::getHechosDeFuente)
                .map(this::generarListaDeHechos)
                .flatMap(listaDeHechos->{
                    listaDeHechos.forEach(hechoRepository::save);
                    //todo loggeamos que se guardaron todos
                    return Mono.empty();
                })
                .onErrorResume(e->{
                    //todo loggeamos la operacion
                    return Mono.empty();
                })
                .then();
    }


}

