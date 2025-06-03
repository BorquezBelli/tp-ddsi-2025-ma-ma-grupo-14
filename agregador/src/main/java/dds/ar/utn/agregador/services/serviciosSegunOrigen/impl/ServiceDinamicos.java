package dds.ar.utn.agregador.services.serviciosSegunOrigen.impl;

import dds.ar.utn.agregador.models.dto.externals.inputs.HechoInputDTOExternal;
import dds.ar.utn.agregador.models.dto.externals.inputs.ListaDeHechosInputDTO;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.datos.HechoData;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.contenidoMultimedia.TipoContenidoMultimediaTransformer;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.MetaInfo;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.OriginTransformer;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.serviciosSegunOrigen.IServiceSegunOrigen;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;


public class ServiceDinamicos implements IServiceSegunOrigen {

    private final WebClient cliente;
    private final IHechoRepository hechoRepository;
    private final ICategoriaRepository categoriaRepository;

    public ServiceDinamicos(WebClient cliente,IHechoRepository hechoRepository, ICategoriaRepository categoriaRepository) {
        this.cliente = cliente;
        this.hechoRepository = hechoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public Mono<List<Hecho>> obtenerTodosLosHechosEnTiempoReal() {
        //logica de getHechoDeFuente
        return cliente
                .get()
                .uri("/api/hechos")
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(ListaDeHechosInputDTO::getHechos) //ListaDeHechosInputDTO es la clase que contiene la lista, NO una lista
                .map(listHDTOExt->listHDTOExt.stream().map(this::obtenerHechoAGuardarOGenerarSiNoExiste).toList());
    }

    @Override
    public Hecho obtenerHechoByIdHecho(IdHecho idHecho) {
        Hecho hecho = hechoRepository.findById(idHecho);
        if(hecho ==null)
            throw new HechoInvalidoException("No existe hecho en repositorio de hechos");
        return hecho;
    }

    @Override
    public void marcarEliminadoPorIdHecho(IdHecho idHecho) {
        hechoRepository.delete(hechoRepository.findById(idHecho));
        this.deleteFromFuente(idHecho.getId())
                .subscribe();
    }

    private Mono<Void> deleteFromFuente(Long id){
        return cliente
                .delete()
                .uri(builder -> builder.path("/api/hechos/{id}").build(id))
                .retrieve()
                .bodyToMono(Void.class);
    }
    private Hecho obtenerHechoAGuardarOGenerarSiNoExiste(HechoInputDTOExternal hDTOExternal) {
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
                hDTOExternal.getTitulo(),
                hDTOExternal.getDescripcion(),
                categoriaRepository.findByNameAndSaveIfNotExist(hDTOExternal.getCategoria()),
                Ubicacion.of(hDTOExternal.getLatitud(),hDTOExternal.getLongitud()),
                LocalDate.parse(hDTOExternal.getFecha(), DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                ContenidoMultimedia.of(TipoContenidoMultimediaTransformer.transform(hDTOExternal.getTipoContenidoMultimedia()),hDTOExternal.getPath())
        );

        IdHecho idHecho = IdHecho.of(OriginTransformer.transform(hDTOExternal.getOrigen()), hDTOExternal.getId());

        Hecho hecho = hechoRepository.findById(idHecho);
        if(hecho !=null){//si esta creado
            hecho.setData(data);//pisamos toda la informacion de datos
            return hecho;
        }else{//si no esta creado
            return Hecho.of(data, MetaInfo.of(idHecho, LocalDateTime.parse(hDTOExternal.getFechaUltimoIngresoDeDatos(), DateTimeFormatter.ofPattern("yyyy-MM-dd"))));
        }

    }
}
