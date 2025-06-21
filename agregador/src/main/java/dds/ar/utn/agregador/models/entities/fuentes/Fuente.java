package dds.ar.utn.agregador.models.entities.fuentes;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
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

    public Hecho obtenerHechoPorId(Long id){
        return null; //todo la peticion, debe ser block porque no se resuelve asincronicamente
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
    }
}