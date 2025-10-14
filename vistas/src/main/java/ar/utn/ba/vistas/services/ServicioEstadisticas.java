package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.services.internal.WebApiCallerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.reactive.function.client.WebClient;

public class ServicioEstadisticas {

    private static final Logger log = LoggerFactory.getLogger(ServicioEstadisticas.class);
    private final WebClient estadisticas;
    private final String url;
    private final WebApiCallerService webApiCallerService;

    public ServicioEstadisticas(
            WebApiCallerService webApiCallerService,
            @Value("${estadisticasServiceUrl}") String url) {
        this.url = url;
        this.estadisticas = WebClient.builder().build();
        this.webApiCallerService = webApiCallerService;
    }

}
