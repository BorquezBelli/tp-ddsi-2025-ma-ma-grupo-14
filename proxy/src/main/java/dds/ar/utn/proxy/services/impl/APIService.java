package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.config.APIExternaConfig;
import dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechosResponseServiciosExternosDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import dds.ar.utn.proxy.services.IAPIService;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j //En teoria crea automaticamente un LOG
@Service
public class APIService implements IAPIService {
    private final WebClient webClient;
    private final IHechoRepository hechoRepository;
    private final IConversorDTOAHecho conversorDTOAHecho;
    private final String apiKey;


    public APIService(
            WebClient.Builder webClientBuilder,
            IHechoRepository hechoRepository,
            IConversorDTOAHecho conversorDTOAHecho,
            @Value("${api.desastresNaturales.url}") String urlBaseApi,
            @Value("${api.desastresNaturales.key}") String apiKey) {

        this.webClient = webClientBuilder.baseUrl(urlBaseApi).build();
        this.apiKey = apiKey;
        this.hechoRepository = hechoRepository;
        this.conversorDTOAHecho = conversorDTOAHecho;
    }

    @Override
    public List<Hecho> buscarTodosLosHechos() {
        return procesarApi()
                .filter(hecho -> !hecho.getEliminado())
                .collect(Collectors.toList());

    }

    private Stream<Hecho> procesarApi() {
        List<HechoServiciosExternosDTO> hechosDTO = obtenerHechosDeAPI();

        return hechosDTO.stream()
                .map(dto -> conversorDTOAHecho.convertirDTOAHecho(dto, "APIDESASTRESNATURALES"))
                .map(hechoRepository::persistirHecho);

    }

    private List<HechoServiciosExternosDTO> obtenerHechosDeAPI() {
        try {
            return webClient.get()
                    .uri("/api/desastres")
                    .headers(headers -> headers.set("Authorization", "Bearer " + apiKey))
                    .retrieve()
                    .bodyToMono(HechosResponseServiciosExternosDTO.class)
                    .blockOptional()
                    .map(HechosResponseServiciosExternosDTO::getHechosDTOS)
                    .orElse(Collections.emptyList());
        } catch (Exception e) {
            log.error("Error consultando API: {}", e.getMessage());
            return Collections.emptyList();
        }
    }


    @Override
    public Hecho buscarHechoPorID(Long id) {
        return webClient.get()
                .uri("api/desastres/{}",id)
                .retrieve()
                .bodyToMono(HechoServiciosExternosDTO.class)
                .map(hechoServiciosExternosDTO -> conversorDTOAHecho.convertirDTOAHecho(hechoServiciosExternosDTO, "APIDESASTRESNATURALES"))
                .block();
    }
}
