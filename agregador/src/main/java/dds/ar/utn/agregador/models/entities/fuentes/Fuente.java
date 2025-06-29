package dds.ar.utn.agregador.models.entities.fuentes;

import dds.ar.utn.agregador.models.dto.externals.inputs.HechoInputDTOExternal;
import dds.ar.utn.agregador.models.dto.externals.outputs.ConsensoEvaluado;
import dds.ar.utn.agregador.models.dto.externals.outputs.HechoAEvaluarConsenso;
import dds.ar.utn.agregador.models.dto.externals.outputs.ListaDeConsensosEvaluados;
import dds.ar.utn.agregador.models.entities.colecciones.Consenso;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.tipoContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.origenes.Origen;
import dds.ar.utn.agregador.models.entities.origenes.TipoDeOrigen;
import dds.ar.utn.agregador.models.dto.externals.inputs.ListaDeHechosInputDTO;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import dds.ar.utn.agregador.models.repositories.IOrigenRepository;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Component
public class Fuente {
    private String nombre;
    private String descripcion;
    private Long id;
    private String path;
    private TipoDeFuente tipo;
    private WebClient webClient;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IOrigenRepository origenRepository;

    public static Fuente of(Long id, String nombre, String descripcion, String path, TipoDeFuente tipo) {
        return builder()
                .id(id)
                .nombre(nombre)
                .descripcion(descripcion)
                .path(path)
                .tipo(tipo)
                .webClient(WebClient.create(path))//todo -> no se si esto esta bien
                .build();

    }

    public List<Hecho> obtenerHechosDeUnOrigen(Origen origen) {

        String uri = String.format("hechos/%s/%s", origen.getTipo(), origen.getId());
        return webClient.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(ListaDeHechosInputDTO::getHechos)
                .map(listHDTOExt -> listHDTOExt.stream().map(this::generarHecho).toList())
                .block();
    }

    public List<Hecho> obtenerHechosPorTipoDeOrigen(TipoDeOrigen tipo) {

        String uri = String.format("hechos/%s", tipo.toString());
        return webClient.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(ListaDeHechosInputDTO::getHechos)
                .map(listHDTOExt -> listHDTOExt.stream().map(this::generarHecho).toList())
                .block();
        //joaco debe recibir esta peticion pero tiene que internamente no hacer ningun filtrado porque son todos de un mismo origen
    }

    public Hecho obtenerHechoPorId(Long id) {
        String uri = String.format("hechos/%d", id);
        return webClient.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(HechoInputDTOExternal.class)
                .map(this::generarHecho)
                .block();
    }

    public void eliminarHecho(Long id) {
        String uri = String.format("hechos/%d", id);
        webClient.delete()
                .uri(uri)
                .retrieve()
                .bodyToMono(Void.class) // Usar Void.class ya que no te interesa el cuerpo de la respuesta
                .subscribe(); // Suscribirte para disparar la operación sin bloquear
    }

    public Mono<List<Hecho>> obtenerHechosActualizables() {
        if (tipo == TipoDeFuente.PROXY) {
            String uri = "hechos/actualizables";
            return webClient.get()
                    .uri(uri)
                    .retrieve()
                    .bodyToMono(ListaDeHechosInputDTO.class)
                    .map(ListaDeHechosInputDTO::getHechos)
                    .map(listHDTOExt -> listHDTOExt.stream().map(this::generarHecho).toList());
        } else {
            String uri = "hechos/actualizables";
            return webClient.get()
                    .uri(uri)
                    .retrieve()
                    .bodyToMono(ListaDeHechosInputDTO.class)
                    .map(ListaDeHechosInputDTO::getHechos)
                    .map(listHDTOExt -> listHDTOExt.stream().map(this::generarHecho).toList());
        }

    }

    public void enviarResultadosDeEvaluacionDeConsenso(List<ConsensoEvaluado> listaDeEvaluaciones) {

        ListaDeConsensosEvaluados evaluaciones = new ListaDeConsensosEvaluados(listaDeEvaluaciones);

        if (tipo == TipoDeFuente.PROXY) {
            String uri = "hechos/consenso";
            webClient.patch()
                    .uri(uri)
                    .bodyValue(evaluaciones)
                    .retrieve()
                    .bodyToMono(Void.class) // Usar Void.class ya que no te interesa el cuerpo de la respuesta
                    .subscribe(); // Suscribirte para disparar la operación sin bloquear
        }

    }

    public boolean esConsensuado(Hecho hecho) {


        String uri = "hechos/consenso";
        HechoAEvaluarConsenso hechoAEvaluarConsenso = HechoAEvaluarConsenso.of(hecho);

        return Boolean.TRUE.equals(
                webClient.post()
                .uri(uri)
                        .bodyValue(hechoAEvaluarConsenso)
                        .retrieve()
                        .bodyToMono(Boolean.class) // Esperamos un valor booleano (true/false)
                .block()
        ); // Disparamos la operación sin bloquear ni procesar la respuesta
    }

    private Hecho generarHecho(HechoInputDTOExternal hechoInputDTOExternal){

        String idOrigen = String.format("%s-%d", hechoInputDTOExternal.getNombreDeOrigen(), this.id);

        Origen origen =  origenRepository.findById(idOrigen);

        if(origen ==null){
            origen= Origen.of(hechoInputDTOExternal.getNombreDeOrigen(),idOrigen,TipoDeOrigen.valueOf(hechoInputDTOExternal.getTipoDeOrigen()),this);
            origenRepository.save(origen);
        }

        Hecho hecho =Hecho.of(
                hechoInputDTOExternal.getTitulo(),
                hechoInputDTOExternal.getDescripcion(),
                categoriaRepository.findByNameAndSaveIfNotExist(hechoInputDTOExternal.getCategoria()),
                Ubicacion.of(hechoInputDTOExternal.getLatitud(),hechoInputDTOExternal.getLongitud()),
                LocalDate.parse(hechoInputDTOExternal.getFechaAcontecimiento(), DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                ContenidoMultimedia.of(tipoContenidoMultimedia.valueOf(hechoInputDTOExternal.getTipoContenidoMultimedia()),hechoInputDTOExternal.getPath()),
                LocalDate.parse(hechoInputDTOExternal.getFechaAcontecimiento(),DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                origen,
                hechoInputDTOExternal.getConsensos().stream().map(Consenso::valueOf).toList()
        );

        hecho.setId(String.format("%d-%d",this.id,hechoInputDTOExternal.getIdDeHechoEnFuente()));

        return hecho;
    }
}
