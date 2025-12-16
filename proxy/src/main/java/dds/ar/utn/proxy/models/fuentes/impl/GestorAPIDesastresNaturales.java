package dds.ar.utn.proxy.models.fuentes.impl;

import com.fasterxml.jackson.annotation.JsonProperty;
import dds.ar.utn.proxy.config.FuentesConfig;
import  dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.conversores.IConversorDTOAPIaOutputDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoAPIDesastresInputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.fuentes.IFuenteBase;

import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j //En teoria crea automaticamente un LOG
@Component
public class GestorAPIDesastresNaturales implements IFuenteBase {
    private final WebClient webClient;
    private final IHechoRepository hechoRepository;
    private final FuentesConfig fuentesConfig;

    @Autowired
    private IConversorDTOAHecho conversorDTOAHecho;
    @Autowired
    private IConversorDTOAPIaOutputDTO conversorDTOAPIaOutputDTO;



    public GestorAPIDesastresNaturales(
            WebClient.Builder webClientBuilder,
            IHechoRepository hechoRepository,
            FuentesConfig fuentesConfig) {

        this.fuentesConfig = fuentesConfig;
        this.webClient = webClientBuilder.build();
        this.hechoRepository = hechoRepository;
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechos() {
        return fuentesConfig.getFuentes().stream()
                .filter(fuente -> fuente.getTipo().equals("API_EXTERNA"))
                .flatMap(this::procesarInstancia)
                .map(hechoAPIDesastresInputDTO -> conversorDTOAPIaOutputDTO.convertirDTOAPIaOutputDTO(hechoAPIDesastresInputDTO))
                .collect(Collectors.toList());
    }

    private Stream<HechoAPIDesastresInputDTO> procesarInstancia(FuentesConfig.FuenteConfig instancia) {
        try {
           return obtenerHechosDeAPI(instancia).stream()
                   .peek(hechoServiciosExternosDTO -> hechoServiciosExternosDTO.setOrigen("API_EXTERNA"));
        } catch (Exception e) {
            log.error("(buscarTodosLosHechos:Gestor Api)Error en instancia {}: {}", instancia.getId(), e.getMessage());
            return Stream.empty();
        }
    }

    /**
     * Trae TODOS los hechos de la API externa, paginando hasta last_page.
     */
    private List<HechoAPIDesastresInputDTO> obtenerHechosDeAPI(FuentesConfig.FuenteConfig instancia) {
        List<HechoAPIDesastresInputDTO> acumulado = new ArrayList<>();
        int page = 1;
        int perPage = 100; // máximo permitido por la API, Creo que se podria pedirle al a API que te lo pase asi no queda tan hardcodeado pero por ahroa lo dejo asi
        boolean hayMas = true;

        while (hayMas) {
            try {
                PaginatedResponse resp = webClient.get()
                        .uri(instancia.getUrl() + "/api/desastres?page=" + page + "&per_page=" + perPage)
                        .headers(headers -> headers.set("Authorization", "Bearer " + instancia.getApiKey()))
                        .retrieve()
                        .bodyToMono(PaginatedResponse.class)
                        .block();

                if (resp == null || resp.getData() == null || resp.getData().isEmpty()) {
                    hayMas = false;
                    log.info("No hay mas paginas: la ultima fue {}",page);
                } else {
                    acumulado.addAll(resp.getData());
                    hayMas = resp.getCurrentPage() < resp.getLastPage();
                    page++;
                }
            } catch (Exception e) {
                log.error("Error consultando página {} en instancia {}: {}", page, instancia.getId(), e.getMessage());
                break;
            }
        }

        return acumulado;
    }

    /**
     * DTO para mapear la respuesta paginada de la API externa.
     */

    @Getter
    public static class PaginatedResponse {
        @JsonProperty("current_page")
        private int currentPage;

        @JsonProperty("last_page")
        private int lastPage;

        @JsonProperty("next_page_url")
        private String nextPageUrl;

        @Setter
        private List<HechoAPIDesastresInputDTO> data;

    }


}
