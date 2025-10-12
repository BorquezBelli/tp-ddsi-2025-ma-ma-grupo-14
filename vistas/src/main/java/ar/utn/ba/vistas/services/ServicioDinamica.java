package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.dto.HechoDetalladoDTO;
import ar.utn.ba.vistas.services.internal.WebApiCallerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.reactive.function.client.WebClient;

public class ServicioDinamica {

    private static final Logger log = LoggerFactory.getLogger(ServicioDinamica.class);
    private final WebClient dinamicas;
    private final String url;
    private final WebApiCallerService webApiCallerService;

    public ServicioDinamica(
            WebApiCallerService webApiCallerService,
            @Value("${dinamicasServiceUrl}") String url) {
        this.url = url;
        this.dinamicas = WebClient.builder().build();
        this.webApiCallerService = webApiCallerService;
    }

    public HechoDetalladoDTO crearHecho(HechoDetalladoDTO dto) {
        //Validaciones

        HechoDetalladoDTO response = webApiCallerService.post(url+"/crear", dto, HechoDetalladoDTO.class);
        if (response != null) {
            throw new RuntimeException("Error al crear Hecho en el servicio de Dinámicas");
        }
        return response;
    }

}
