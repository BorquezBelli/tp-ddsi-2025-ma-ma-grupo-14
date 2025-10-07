package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.services.internal.WebApiCallerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.reactive.function.client.WebClient;

public class ServicioDinamicas {

    private static final Logger log = LoggerFactory.getLogger(ServicioDinamicas.class);
    private final WebClient dinamicas;
    private final String url;
    private final WebApiCallerService webApiCallerService;

    public ServicioDinamicas(
            WebApiCallerService webApiCallerService,
            @Value("${dinamicasServiceUrl}") String url) {
        this.url = url;
        this.dinamicas = WebClient.builder().build();
        this.webApiCallerService = webApiCallerService;
    }

}
