package dds.ar.utn.agregador.utils.impl;

import dds.ar.utn.agregador.utils.IServicioEstadisticas;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class ServicioEstadisticas implements IServicioEstadisticas {

    public ServicioEstadisticas(@Value("${estadisticas.url.url}") String estadisticasUrl) {
        webClient = WebClient.create(estadisticasUrl);
    }

    private final WebClient webClient;


    @Override
    public Void informarEliminacionDeHecho(String id) {
        webClient.delete()
                .uri("hechos/{id}",id)
                .retrieve()
                .bodyToMono(Void.class) // Usar Void.class ya que no te interesa el cuerpo de la respuesta
                .subscribe(); // Suscribirte para disparar la operación sin bloquear
        return null;
    }

    @Override
    public Void informarEliminacionDeColeccion(String id) {
        webClient.delete()
                .uri("colecciones/{id}",id)
                .retrieve()
                .bodyToMono(Void.class) // Usar Void.class ya que no te interesa el cuerpo de la respuesta
                .subscribe(); // Suscribirte para disparar la operación sin bloquear
        return null;
    }
}
