package dds.ar.utn.agregador.models.entities.fuentes;

import dds.ar.utn.agregador.models.dto.externals.outputs.ConsensoEvaluado;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.origenes.Origen;
import dds.ar.utn.agregador.models.entities.origenes.TipoDeOrigen;
import dds.ar.utn.agregador.models.dto.externals.inputs.ListaDeHechosInputDTO;
import lombok.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Fuente {
    private String nombre;
    private String descripcion;
    private Long id;
    private String path;
    private TipoDeFuente tipo;
    private WebClient webClient;

    public static Fuente of(Long id,String nombre, String descripcion, String path, TipoDeFuente tipo) {
        return builder()
                .id(id)
                .nombre(nombre)
                .descripcion(descripcion)
                .path(path)
                .tipo(tipo)
                .webClient(WebClient.create(path))//todo -> no se si esto esta bien
                .build();

    }

    public List<Hecho> obtenerHechosDeUnOrigen(Origen origen){

        String uri = String.format("hechos/%s/%s",origen.getTipo(),origen.getId());
        return webClient.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(response -> /*todo convertir json con lista de hechos input a lista de hechos*/)
                .block();
    }

    public List<Hecho> obtenerHechosPorTipoDeOrigen(TipoDeOrigen tipo){

        String uri = String.format("hechos/%s",tipo.toString());
        return webClient.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(response -> /*todo convertir json con lista de hechos input a lista de hechos*/)
                .block();
        //todo, joaco debe recibir esta peticion pero tiene que internamente no hacer ningun filtrado porque son todos de un mismo origen
    }

    public Hecho obtenerHechoPorId(Long id){
        return null;
        //todo la peticion, debe ser block porque no se resuelve asincronicamente
    }

    public Hecho eliminarHecho(Long id){
        return null; //todo la peticion, debe ser block porque no se resuelve asincronicamente
    }

    public Mono<List<Hecho>> obtenerHechosActualizables(){
        if(tipo == TipoDeFuente.PROXY){
            //todo la peticion, debe ser block porque no se resuelve asincronicamente
                //debemos pedir todos los hechos nuevos o actualizados de tipo API EXTERNA (query params)
        }else{
            //todo la peticion, debe ser block porque no se resuelve asincronicamente
            //debemos pedir todos los hechos nuevos o actualizados
        }
        return null;
    }

    public void enviarResultadosDeEvaluacionDeConsenso(List<ConsensoEvaluado> evaluaciones){
        if(tipo == TipoDeFuente.PROXY){
            //todo peticion de consensos evaluados
        }

    }

    public boolean esConsensuado(Hecho hecho){
        return false;
        //todo peticion de si es consensuado o no
    }
}