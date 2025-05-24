package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.config.APIExternaConfig;
import dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechosResponseServiciosExternosDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import dds.ar.utn.proxy.services.IAPIService;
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
    private final APIExternaConfig apiExternaConfig;
    private final IHechoRepository hechoRepository;
    private final IConversorDTOAHecho conversorDTOAHecho;


    public APIService(APIExternaConfig apiExternaConfig, WebClient.Builder webClientBuilder, IHechoRepository hechoRepository, IConversorDTOAHecho conversorDTOAHecho) {
        this.webClient = webClientBuilder.build();
        this.apiExternaConfig = apiExternaConfig;
        this.hechoRepository = hechoRepository;
        this.conversorDTOAHecho = conversorDTOAHecho;
    }

   @Override
   public List<Hecho> buscarTodosLosHechos() {
       return apiExternaConfig.getIntancias().stream()
               .flatMap(this::procesarInstancia)
               .filter(hecho -> !hecho.getEliminado())
               .collect(Collectors.toList());
   }

    private Stream<Hecho> procesarInstancia(APIExternaConfig.Instancia instancia) {
        try {
            List<HechoServiciosExternosDTO> hechosDTO = obtenerHechosDesdeInstancia(instancia);
            return hechosDTO.stream()
                    .map(dto -> conversorDTOAHecho.convertirDTOAHecho(dto, instancia.getId()))
                    .map(hechoRepository::persistirHecho);
        } catch (Exception e) {
            log.error("Error en instancia {}: {}", instancia.getId(), e.getMessage());
            return Stream.empty();
        }
    }

    private List<HechoServiciosExternosDTO> obtenerHechosDesdeInstancia(APIExternaConfig.Instancia instancia) {
        return webClient.get()
                .uri(construirUriParaInstancia(instancia))
                .headers(headers -> headers.set("Authorization", "Bearer " + instancia.getKey()))
                .retrieve()
                .bodyToMono(HechosResponseServiciosExternosDTO.class)
                .blockOptional()
                .map(HechosResponseServiciosExternosDTO::getHechosDTOS)
                .orElse(Collections.emptyList());
    }

    private String construirUriParaInstancia (APIExternaConfig.Instancia instancia){
        return instancia.getUrl() + instancia.getGetHechos();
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
