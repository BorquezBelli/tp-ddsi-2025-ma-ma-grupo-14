package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.dto.HechoDetalladoDTO;
import ar.utn.ba.vistas.services.internal.WebApiCallerService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class ServicioDinamica {

    private static final Logger log = LoggerFactory.getLogger(ServicioDinamica.class);
    private final WebClient dinamicas;
    private final String url;
    private final WebApiCallerService webApiCallerService;
    private final ObjectMapper objectMapper;

    public ServicioDinamica(
            WebApiCallerService webApiCallerService,
            ObjectMapper objectMapper,
            @Value("${dinamicasServiceUrl}") String url) {
        this.url = url;
        this.dinamicas = WebClient.builder().build();
        this.webApiCallerService = webApiCallerService;
        this.objectMapper = objectMapper;
    }

    public HechoDetalladoDTO crearHecho(HechoDetalladoDTO dto) {
        // Validaciones mínimas
        if (dto == null) throw new IllegalArgumentException("DTO nulo");
        if (dto.getTitulo() == null || dto.getTitulo().trim().isEmpty()) throw new IllegalArgumentException("Título requerido");
        if (dto.getCategoria() == null || dto.getCategoria().trim().isEmpty()) throw new IllegalArgumentException("Categoría requerida");
        if (dto.getFechaAcontecimiento() == null) throw new IllegalArgumentException("Fecha de acontecimiento requerida");

        // DEBUG:
        try {
            String json = objectMapper.writeValueAsString(dto);
            log.info("JSON enviado a Dinámicas POST {}/crear: {}", url, json);
        } catch (JsonProcessingException e) {
            log.warn("No se pudo serializar el DTO a JSON", e);
        }

        HechoDetalladoDTO response = webApiCallerService.postNoAuth(url+"/crear", dto, HechoDetalladoDTO.class);
        //HechoDetalladoDTO response = webApiCallerService.post(url+"/crear", dto, HechoDetalladoDTO.class);
        if (response == null) {
            throw new RuntimeException("Error al crear Hecho en el servicio de Dinámicas");
        }
        return response;
    }

}
