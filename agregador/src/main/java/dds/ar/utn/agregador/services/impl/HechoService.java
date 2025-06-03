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
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.IDTransformer;
import dds.ar.utn.agregador.models.entities.hechos.datos.HechoData;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.MetaInfo;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.OriginTransformer;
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
        //todo si funciona borrar lineas 67, 68 y 69
        serviciosSegunOrigen=new HashMap<>();
        serviciosSegunOrigen.put(Origen.FuenteEstatica, new ServiceEstaticos(clientBuilder.baseUrl("http://localhost:" + fuenteEstaticaPort).build(),hechoRepository,categoriaRepository));
        serviciosSegunOrigen.put(Origen.FuenteDinamica, new ServiceDinamicos(clientBuilder.baseUrl("http://localhost:" + fuenteDinamicaPort).build(),hechoRepository,categoriaRepository));
        serviciosSegunOrigen.put(Origen.FuenteProxy, new ServiceProxy(clientBuilder.baseUrl("http://localhost:" + fuenteProxyPort).build(), categoriaRepository));
        serviciosSegunOrigen.put(Origen.Manual, new ServiceManuales(hechoRepository));
    }

    @Override
    public void etiquetar(String idAlfanumerico, EtiquetaInputDTO etiquetaOutputDTO) {
        Hecho hecho = hechoRepository.findById(IDTransformer.transformID(idAlfanumerico));//todo esperar respuesta de eze sobre como manejamos la etiquetacion
        if(hecho==null) {
            throw new HechoInvalidoException(String.format("No se puede etiquetar el hecho %s ",idAlfanumerico));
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
                Ubicacion.of(hechoInputDTO.getLatitud(),hechoInputDTO.getLongitud()),
                LocalDate.parse(hechoInputDTO.getFecha(), DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                ContenidoMultimedia.of(TipoContenidoMultimediaTransformer.transform(hechoInputDTO.getTipoContenidoMultimedia()),hechoInputDTO.getPath())
        );
        MetaInfo metaData = MetaInfo.of(IdHecho.of(Origen.Manual,id), LocalDateTime.now());
        Hecho hecho=Hecho.of(data,metaData);//crear nuevo hecho manual a partir del dto
        hechoRepository.save(hecho);
        return HechoOutputDTO.of(hecho);
    }

    @Override
    public Mono<Void> actualizarRepositorio() { //esta bien que devuelva mono porque lo usa un scheduler
        /*
        Se trae los hechos de fuentes dinamicas y estaticas y a cada uno le hace save
        los hechos manuales se agregan directamente al repositorio
         */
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
    public HechoOutputDTO buscarHechoDTOPorIdAlfanumerico(String idAlfanumerico) {//recibe un id como string y no como idHecho porque solo se pueden recibir DTOS
        //obtiene un id alfanumerico y devuelve el hechoDTO segun su origen
        //si el origen es d o e, lo busca del repo
        //si el origen es p, lo busca de la fuente

        IdHecho idHecho = IDTransformer.transformID(idAlfanumerico);
        if(idHecho.getOrigen() == Origen.FuenteEstatica || idHecho.getOrigen() == Origen.FuenteDinamica || idHecho.getOrigen() == Origen.Manual){
            Hecho hecho = hechoRepository.findById(idHecho);
            if(hecho ==null)
                throw new HechoInvalidoException("No existe hecho en repositorio de hechos");
            return HechoOutputDTO.of(hecho);
        }else{
            Hecho hecho = getHechoFromFuente(clienteFuenteProxy,idHecho.getId()); //esta bien que sea bloqueante porque no podemos seguir hasta no recibirlo
            if(hecho==null)//todo como nos enteramos que el hecho recibido no lo encontro la fuente proxy?
                throw new HechoInvalidoException("Fuente proxy no tiene un hecho con este id");
            return HechoOutputDTO.of(hecho);
        }

    }


    @Override
    public Mono<List<HechoOutputDTO>> buscarTodosLosHechosDTOActuales() {//esta bien que devuelva mono porque lo recibe el controller
        //obtiene dtos de los hechos no eliminados del repo y del servicio proxy
        return this.getHechosDeFuente(clienteFuenteProxy)
                .map(listaDeHechosProxy->{
                    List<Hecho> allHechos = hechoRepository.findByEliminado(false);//estaticos, dinamicos y manuales
                    allHechos.addAll(listaDeHechosProxy);
                    return allHechos.stream().map(HechoOutputDTO::of).toList();
                });
    }

    //--------------------------IHechoForColeccionService----------------------------------------------------------------------------


    // (!)(!)(!)(!)(!) si, repiten logica, pero es que no quiero que metodos de interfaces distintas tengan que ver
    // ---------------------> podria separar la logica en otro metodo privado

    @Override
    public Mono<List<Hecho>> buscarTodosLosHechosActuales(){//este metodo obtiene todos los hechos NO eliminados actuales
        //se trae los hechos de proxy y los del repo no eliminados

        //cuando lo ocupa el controller esta bien que devuelva mono
        //cuando lo ocupa el controller de colecciones, usa .block() para esperar a si o si recibir los hechos antes de seguir
        return this.getHechosDeFuente(clienteFuenteProxy)
                .map(listaDeHechosProxy->{
                    List<Hecho> allHechos = hechoRepository.findByEliminado(false);//estaticos, dinamicos y manuales
                    allHechos.addAll(listaDeHechosProxy);
                    return allHechos;
                });
    }

    @Override
    public List<Hecho> buscarTodosLosHechosDelRepositorioNoEliminados() {

        //se trae los hechos dinamicos, estaticos y manuales actuales (NO eliminados)
        //para actualizar colecciones
        return hechoRepository.findByEliminado(false);
    }

    //--------------------------IHechoForSolicitudService----------------------------------------------------------------------------

    @Override
    public Hecho buscarHechoPorIdHecho(IdHecho idHecho) {
        //obtiene un id alfanumerico y devuelve el hechoDTO segun su origen
        //si el origen es d o e, lo busca del repo
        //si el origen es p, lo busca de la fuente

        if(idHecho.getOrigen() == Origen.FuenteEstatica || idHecho.getOrigen() == Origen.FuenteDinamica || idHecho.getOrigen() == Origen.Manual){
            Hecho hecho = hechoRepository.findById(idHecho);
            if(hecho ==null)
                throw new HechoInvalidoException("No existe hecho en repositorio de hechos");
            return hecho;
        }else{
            Hecho hecho = getHechoFromFuente(clienteFuenteProxy,idHecho.getId()); //esta bien que sea bloqueante porque no podemos seguir hasta no recibirlo
            if(hecho==null)//todo como nos enteramos que el hecho recibido no lo encontro la fuente proxy?
                throw new HechoInvalidoException("Fuente proxy no tiene un hecho con este id");
            return hecho;
        }

    }

    @Override
    public void marcarEliminadoPorIdHecho(IdHecho idHecho) {// por que un id y no un hecho? porque segun el id, este puede estar en en el repo o no (esto ultimo es si ex proxy)
        // un string porque siempre ingresan dtos, no entidades de dominio
        // osea, el service tiene el metodo delete(id) y el repositorio de hechos el delete(hecho)
        /*
        ¿Que hace?
        busca segun id un hecho, lo marca como eliminado (e y d) y lo elimina de su fuente
        */
        if(idHecho.getOrigen() == Origen.FuenteEstatica){
            hechoRepository.delete(hechoRepository.findById(idHecho));
            deleteFromFuente(clienteFuenteEstatica, idHecho.getId())
                    .subscribe();
        }else if( idHecho.getOrigen() == Origen.FuenteDinamica){
            hechoRepository.delete(hechoRepository.findById(idHecho));
            deleteFromFuente(clienteFuenteDinamica, idHecho.getId())
                    .subscribe();
        }else if(idHecho.getOrigen() == Origen.Manual){
            hechoRepository.delete(hechoRepository.findById(idHecho));
        } else{
            deleteFromFuente(clienteFuenteProxy, idHecho.getId())
                    .subscribe();
        }
        //hago suscribe porque no me importa que pasa con el cliente
    }
    //--------------------------Privadas----------------------------------------------------------------------------

    private Hecho obtenerHechoAGuardar(HechoInputDTOExternal hDTO){ //debe devolver una instancia de hecho, o ya esta en repo o es nueva, pero si o si esta actual
        //en los externos vienen Long id y char Origen
        // debe obtener un hechoExterno y dejarlo listo como para hacer save, guardarlo en una coleccion o mostrarlo
        //cuando pedimos todos los hechos de una fuente
        //cuando actualizamos repo
        //estaticos y dinamicos
        //cuando pedimos todos los hechos actuales de todas las fuentes
        //al crear una coleccion
        //estaticos, dinamicos y proxy
        //al querer mostrarselos al visualizador
        //estaticos, dinamicos y proxy

        //cuando pedimos un hecho especifico a una fuente
        //visualizador pide hecho especifico
        //estatico, dinamico o proxy

        HechoData data = HechoData.of(
                hDTO.getTitulo(),
                hDTO.getDescripcion(),
                categoriaRepository.findByNameAndSaveIfNotExist(hDTO.getCategoria()),
                Ubicacion.of(hDTO.getLatitud(),hDTO.getLongitud()),
                LocalDate.parse(hDTO.getFecha(), DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                ContenidoMultimedia.of(TipoContenidoMultimediaTransformer.transform(hDTO.getTipoContenidoMultimedia()),hDTO.getPath())
        );

        IdHecho idHecho = IdHecho.of(OriginTransformer.transform(hDTO.getOrigen()), hDTO.getId());

        if(idHecho.getOrigen() == Origen.FuenteEstatica || idHecho.getOrigen() == Origen.FuenteDinamica || idHecho.getOrigen() == Origen.Manual){ //fijate que aca no llegaron hechos manuales
            Hecho hecho = hechoRepository.findById(idHecho);
            if(hecho !=null){//si esta creado
                hecho.setData(data);//pisamos toda la informacion de datos
                return hecho;
            }else{//si no esta creado
                return Hecho.of(data,MetaInfo.of(idHecho,LocalDateTime.parse(hDTO.getFechaUltimoIngresoDeDatos(), DateTimeFormatter.ofPattern("yyyy-MM-dd"))));
            }
        }else{
            return Hecho.of(data,MetaInfo.of(idHecho,LocalDateTime.parse(hDTO.getFechaUltimoIngresoDeDatos(), DateTimeFormatter.ofPattern("yyyy-MM-dd"))));
        }


        //aqui no hacemos save

    }

    private Mono<List<Hecho>> getHechosDeFuente(WebClient cliente){ //obtiene los hechos NO ELIMINADOS de la fuente pasada por parametro
        //se trae todos los hechos de una fuente A GUARDAR
        //esta bien que devuelva mono porque es asincronico y ademas es privado
        return cliente
                .get()
                .uri("/api/hechos")
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(ListaDeHechosInputDTO::getHechos) //ListaDeHechosInputDTO es la clase que contiene la lista, NO una lista
                .map(listHDTOExt->listHDTOExt.stream().map(this::obtenerHechoAGuardar).toList());
    }

    private Hecho getHechoFromFuente(WebClient cliente, Long idLong){
        //SE TRAE UN HECHO ESPECIFICO DE UNA FUENTE A GUARDAR
        //esta bien que devuelva mono porque es asincronico y ademas es privado
        String uri = String.format("/api/hechos/%s",idLong.toString());
        return cliente
                .get()
                .uri(uri)
                .retrieve()
                .bodyToMono(HechoInputDTOExternal.class)
                .map(this::obtenerHechoAGuardar)
                .block();

    }

    private Mono<Void> deleteFromFuente(WebClient cliente, Long idLong){
        //PIDE ELIMINAR UN HECHO ESPECIFIFCO DE UNA FUENTE, NO RETORNA NADA
        //debe operar asincronicamente, por eso devuelve Mono<Void> además no me importa la respuesta
        return cliente
                .delete()
                .uri(builder -> builder.path("/api/hechos/{id}").build(idLong))
                .retrieve()
                .bodyToMono(Void.class);
    }
}
