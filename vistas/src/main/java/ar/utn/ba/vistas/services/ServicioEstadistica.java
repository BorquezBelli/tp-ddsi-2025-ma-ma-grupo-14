package ar.utn.ba.vistas.services;

import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class ServicioEstadistica {

    private final WebClient webClient;

    public ServicioEstadistica(WebClient.Builder builder,
                               @Value("${estadisticasServiceUrl}") String url) {
        this.webClient = builder.baseUrl(url).build();
    }

    public Mono<String> topProvinciaColeccion(String coleccionId) {
        if (coleccionId == null || coleccionId.isBlank()) return Mono.just("");
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/estadisticas/top-provincia-coleccion/{coleccionId}")
                        .build(coleccionId))
                .retrieve()
                .bodyToMono(String.class)
                .onErrorReturn("");
    }

    public Mono<String> topCategoria() {
        return webClient.get()
                .uri("/estadisticas/top-categoria")
                .retrieve()
                .bodyToMono(String.class)
                .onErrorReturn("");
    }

    public Mono<String> topProvinciaDeCategoria(String categoria) {
        if (categoria == null || categoria.isBlank()) return Mono.just("");
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/estadisticas/top-provincia-categoria/{categoria}")
                        .build(categoria))
                .retrieve()
                .bodyToMono(String.class)
                .onErrorReturn("");
    }

    public Mono<String> topHoraDeCategoria(String categoria) {
        if (categoria == null || categoria.isBlank()) return Mono.just("");
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/estadisticas/top-hora-hechos-categoria/{categoria}")
                        .build(categoria))
                .retrieve()
                .bodyToMono(String.class)
                .onErrorReturn("");
    }

    public Mono<String> cantidadSolicitudesSpam() {
        return webClient.get()
                .uri("/estadisticas/cantidad-solicitudes-spam")
                .retrieve()
                .bodyToMono(String.class)
                .onErrorReturn("");
    }

    public Mono<Resource> descargarCSV() {
        return webClient.get()
                .uri("/estadisticas/generar-csv")
                .accept(MediaType.parseMediaType("text/csv"))
                .retrieve()
                .bodyToMono(Resource.class);
    }
}
