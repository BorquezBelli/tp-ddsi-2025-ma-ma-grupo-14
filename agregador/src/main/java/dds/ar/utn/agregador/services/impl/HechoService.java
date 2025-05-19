package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.externals.inputs.HechoInputDTOExternal;
import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.externals.inputs.ListaDeHechosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.contenidoMultimedia.TipoContenidoMultimediaTransformer;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.IDGenerator;
import dds.ar.utn.agregador.models.entities.hechos.datos.HechoData;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.MetaInfo;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.OriginTransformer;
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

    private final WebClient clienteFuenteEstatica;
    private final WebClient clienteFuenteDinamica;
    private final WebClient clienteFuenteProxy;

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
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO) {

    }

    @Override
    public HechoOutputDTO crearManualmente(HechoInputDTO hechoInputDTO) {
       Long id = manualIdGenerator.incrementAndGet();

       //crear nuevo hecho manual a partir del dto
        // hacer save
        return null;
    }

    @Override
    public void save(Hecho hecho) {
        hechoRepository.save(hecho);
    }

    private Hecho obtenerHechoAGuardar(HechoInputDTOExternal hDTO){ //debe devolver una instancia de hecho, o ya esta en repo o es nueva, pero si o si esta actual
        Origen origen = OriginTransformer.transform(hDTO.getOrigen());
        String id = IDGenerator.generateID(hDTO.getId(),origen);

        HechoData data = new HechoData(
                hDTO.getTitulo(),
                hDTO.getDescripcion(),
                categoriaRepository.findByNameAndSaveIfNotExist(hDTO.getCategoria()),
                Ubicacion.of(hDTO.getLatitud(),hDTO.getLongitud()),
                LocalDate.parse(hDTO.getFecha(), DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                ContenidoMultimedia.of(TipoContenidoMultimediaTransformer.transform(hDTO.getTipoContenidoMultimedia()),hDTO.getPath())
        );

        Hecho hecho = hechoRepository.findById(id);
        if(hecho !=null){//si esta creado
            hecho.setData(data);//pisamos toda la informacion de datos
            return hecho;
        }else{//si no esta creado
            MetaInfo metaData = MetaInfo.of(origen, id); //creo la metadata
            return Hecho.of(data,metaData);
        }
        //el repositorio
            //si ya existe instancia -> la pisa, pero nosotros justamente nos encargamos de pisarla con la misma instancia (YA ACTUAL)
            // si no existe, la agrega, y como es nueva ya es actual
        
    }

    @Override
    public Mono<Void> actualizarRepositorio() {
        return Flux.just(clienteFuenteEstatica,clienteFuenteDinamica)
                .flatMap(this::getHechosDeFuente)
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

    @Override
    public List<Hecho> findAllFromRepository() {
        return hechoRepository.findAll();
    }

    @Override
    public Mono<List<HechoOutputDTO>> findAllHechosDTO() { //obtiene DTOS de todos los hechos NO ELIMINADOS + hechos proxy
        return this.findAllHechos().map(allHechos->allHechos.stream().map(this::hechoOutputDTO).toList());
        //importantisimo: devuelve solo los hechos NO eliminados
    }

    @Override
    public Mono<List<Hecho>> findAllHechos(){//este metodo obtiene todos los hechos NO eliminados actuales
        return this.getHechosDeFuente(clienteFuenteProxy)
                .map(listaDeHechosProxy->{
                    List<Hecho> allHechos = hechoRepository.findByEliminado(false);;
                    allHechos.addAll(listaDeHechosProxy);
                    return allHechos;
                });
    }

    @Override
    public HechoOutputDTO findById(String id) {
        //segun el id vemos donde pedimos el hecho, si al repo o servicio proxy
        return null;
    }

    private Mono<List<Hecho>> getHechosDeFuente(WebClient cliente){ //obtiene los hechos NO ELIMINADOS de la fuente pasada por parametro
        return cliente
                .get()
                .uri("/api/hechos")
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(ListaDeHechosInputDTO::getHechos) //ListaDeHechosInputDTO es la clase que contiene la lista, NO una lista
                .map(listHDTOExt->listHDTOExt.stream().map(this::obtenerHechoAGuardar).toList());
    }

    private HechoOutputDTO hechoOutputDTO(Hecho hecho){
        return new HechoOutputDTO(
                hecho.getTitulo(),
                hecho.getDescripcion(),
                hecho.getCategoria().getNombre(),
                String.format("(%s;%s)",hecho.getUbicacion().getLatitud().toString(),hecho.getUbicacion().getLongitud().toString()),
                hecho.getFecha().toString(),
                hecho.getContenidoMultimedia().getPath());
    }


}

