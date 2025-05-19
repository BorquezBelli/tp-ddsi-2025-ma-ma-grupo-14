package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.config.APIExternaConfig;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechosResponseServiciosExternosDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import dds.ar.utn.proxy.services.IAPIDesastresNaturalesService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j //En teoria crea automaticamente un LOG
@Service
public class APIDesastresNaturalesService implements IAPIDesastresNaturalesService {
    private final WebClient webClient;
    private final APIExternaConfig apiExternaConfig; //CAMBIAR POR UN CONFIG SOLO PARA APIs
    private final IHechoRepository hechoRepository;


    public APIDesastresNaturalesService(APIExternaConfig apiExternaConfig, WebClient.Builder webClientBuilder, IHechoRepository hechoRepository) {
        this.webClient = webClientBuilder.build();
        this.apiExternaConfig = apiExternaConfig;
        this.hechoRepository = hechoRepository;
    }

    //NOTAS:
    //Esta funcion en esta entrega podria ser mas facil? Si, pero me imagino que nos vamos a tener que integrar a mas de una api entonces hago una generica
    //para que permita tener mas apis conectadas
    @Override
    public List<Hecho> buscarTodos() {
        return apiExternaConfig.getIntancias().stream()
                .flatMap(instancia -> {
                    try {
                        return webClient.get()
                                .uri(construirUriParaInstancia(instancia))
                                .headers(headers -> headers.set("Authorization", "Bearer " + instancia.getKey()))
                                .retrieve()
                                .bodyToMono(HechosResponseServiciosExternosDTO.class)
                                .blockOptional()
                                .map(dto -> dto.getHechosDTOS().stream()
                                        .map(hechoDTO -> convertirDTOAHecho(hechoDTO, instancia.getId()))  // Convertir cada DTO a Hecho
                                        .collect(Collectors.toList()))
                                .orElse(Collections.emptyList())
                                .stream()
                                .map(hechoRepository::persistirSiNoExiste);
                    } catch (Exception e) {
                        log.error("Error en instancia {}: {}", instancia.getId(), e.getMessage());
                        return Stream.empty();
                    }
                })
                .collect(Collectors.toList());
    }

    private String construirUriParaInstancia (APIExternaConfig.Instancia instancia){
        return instancia.getUrl() + instancia.getGetHechos();
    }

    private Hecho convertirDTOAHecho(HechoServiciosExternosDTO dto, String nombreFuente) {
        return Hecho.of(
                nombreFuente + ":" + dto.getId(), //Le pongo ese : para que despues con la funcion SPLIT poder sacar el ID exacto por si lo necesito
                dto.getTitulo(),
                dto.getDescripcion(),
                dto.getCategoria(),
                dto.getLatitud(),
                dto.getLongitud(),
                dto.getFecha_hecho(),
                dto.getTipoContenidoMultimedia(),
                dto.getPath(),
                false);
    }


    @Override
    public Hecho buscarPorID(Long id) {
        return null;
    }
}
