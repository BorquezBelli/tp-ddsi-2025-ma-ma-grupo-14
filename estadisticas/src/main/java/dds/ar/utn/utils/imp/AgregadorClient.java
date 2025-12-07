package dds.ar.utn.utils.imp;

import dds.ar.utn.models.dtos.input.ColeccionInputDTO;
import dds.ar.utn.models.dtos.input.HechoInputDTO;
import dds.ar.utn.models.dtos.input.SolicitudInputDTO;
import dds.ar.utn.utils.IAgregadorClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.sql.Time;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class AgregadorClient implements IAgregadorClient {
    private final WebClient webClient;

    public AgregadorClient(@Value("${agregador.base-url}") String baseUrl) {

        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    @Override
    public List<HechoInputDTO> traerHechos() {
        return webClient.get().uri(uriBuilder -> uriBuilder
                        .path("api/estadisticas/hechos")
                        //.queryParam("fechaLimiteActualizacion",LocalDateTime.now().minusHours(1).toString())
                        .queryParam("fechaLimiteActualizacion","2025-11-27T15:00:00")
                        .build())
                .retrieve()
                .bodyToFlux(HechoInputDTO.class)
                .collectList()
                .block();
    }

    @Override
    public List<SolicitudInputDTO> traerSolicitudes() {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("api/estadisticas/solicitudesDeEliminacion")
                        //.queryParam("fechaLimiteActualizacion",LocalDateTime.now().minusHours(1).toString())
                        .queryParam("fechaLimiteActualizacion","2025-11-27T15:00:00")
                        .build())
                .retrieve()
                .bodyToFlux(SolicitudInputDTO.class)
                .collectList()
                .block();
    }



    @Override
    public List<ColeccionInputDTO> traerColecciones() {
        return webClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("api/estadisticas/colecciones")
                        //.queryParam("fechaLimiteActualizacion",LocalDateTime.now().minusHours(1).toString())
                        .queryParam("fechaLimiteActualizacion","2025-11-27T15:00:00")
                        .build())
                .retrieve()
                .bodyToFlux(ColeccionInputDTO.class)
                .collectList()
                .block();
    }
}
