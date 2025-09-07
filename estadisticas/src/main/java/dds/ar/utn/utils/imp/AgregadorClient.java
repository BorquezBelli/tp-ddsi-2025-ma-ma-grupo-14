package dds.ar.utn.utils.imp;

import dds.ar.utn.models.dtos.input.ColeccionInputDTO;
import dds.ar.utn.models.dtos.input.HechoInputDTO;
import dds.ar.utn.models.dtos.input.SolicitudInputDTO;
import dds.ar.utn.utils.IAgregadorClient;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
public class AgregadorClient implements IAgregadorClient {
    private final WebClient webClient;

    public AgregadorClient() {
        this.webClient = WebClient.builder().baseUrl("VERLO DESPUES").build();
    }

    @Override
    public List<HechoInputDTO> traerHechos() {
        return webClient.get().uri("FIJARSE EN AGREGADOR")
                .retrieve()
                .bodyToFlux(HechoInputDTO.class)
                .collectList()
                .block();
    }

    @Override
    public List<ColeccionInputDTO> traerColecciones() {
        return webClient.get().uri("FIJARSE EN AGREGADOR")
                .retrieve()
                .bodyToFlux(ColeccionInputDTO.class)
                .collectList()
                .block();
    }

    @Override
    public List<SolicitudInputDTO> traerSolicitudes() {
        return webClient.get().uri("FIJARSE EN AGREGADOR")
                .retrieve()
                .bodyToFlux(SolicitudInputDTO.class)
                .collectList()
                .block() ;
    }
}
