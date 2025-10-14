package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.dto.PaginaDeColeccionesDTO;
import ar.utn.ba.vistas.services.internal.WebApiCallerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;

public class ServicioEstatico {

    private static final Logger log = LoggerFactory.getLogger(ServicioEstatico.class);
    private final WebClient estaticas;
    private final String url;
    private final WebApiCallerService webApiCallerService;

    public ServicioEstatico(
            WebApiCallerService webApiCallerService,
            @Value("${estaticasServiceUrl}") String url) {
        this.url = url;
        this.estaticas = WebClient.builder().build();
        this.webApiCallerService = webApiCallerService;
    }

    public Integer handleFileUpload(MultipartFile archivo) {
        return estaticas.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/hechos/subir-csv")
                        .queryParam("file", archivo)
                        .build())
                .retrieve()
                .bodyToMono(Integer.class)
                .block();
    }

}
