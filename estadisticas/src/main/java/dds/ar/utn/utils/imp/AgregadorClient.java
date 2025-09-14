package dds.ar.utn.utils.imp;

import dds.ar.utn.models.dtos.input.ColeccionInputDTO;
import dds.ar.utn.models.dtos.input.HechoInputDTO;
import dds.ar.utn.models.dtos.input.SolicitudInputDTO;
import dds.ar.utn.utils.IAgregadorClient;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.sql.Time;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class AgregadorClient implements IAgregadorClient {
    private final WebClient webClient;

    public AgregadorClient() {
        this.webClient = WebClient.builder().baseUrl("/api/estadisticas").build();
    }


    @Override
    public List<HechoInputDTO> traerHechos() {
        return webClient.post().uri("/hechos")
                .bodyValue(LocalDateTime.now().minusHours(1).toString())//Esta medio hardcodeado pero bueno, tampoco me quiero hacer mucho lio
                .retrieve()
                .bodyToFlux(HechoInputDTO.class)
                .collectList()
                .block();
    }

    @Override
    public List<ColeccionInputDTO> traerColecciones() {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/metamapa/colecciones")
                        .queryParam(LocalDateTime.now().minusHours(1).toString())
                        .build())
                .retrieve()
                .bodyToFlux(ColeccionInputDTO.class)
                .collectList()
                .block();
    }



    @Override
    public List<SolicitudInputDTO> traerSolicitudes() {
        return webClient.post().uri("solicitudesDeEliminacion")
                .bodyValue(LocalDateTime.now().minusHours(1).toString())
                .retrieve()
                .bodyToFlux(SolicitudInputDTO.class)
                .collectList()
                .block() ;
    }
}
