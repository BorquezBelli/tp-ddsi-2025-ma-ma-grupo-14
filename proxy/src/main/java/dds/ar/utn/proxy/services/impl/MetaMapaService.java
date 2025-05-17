package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.config.MetaMapaConfig;
import dds.ar.utn.proxy.models.dtos.external.APIDesastresNaturales.DesastresNaturalesAPIHechoDTO;
import dds.ar.utn.proxy.models.dtos.external.APIDesastresNaturales.DesastresNaturalesAPIHechosResponseDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IMetaMapaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j //En teoria crea automaticamente un LOG
@Service
public class MetaMapaService {
    private final MetaMapaConfig metaMapaConfig;
    private final WebClient webClient;
    private final IMetaMapaRepository metaMapaRepository;

     public MetaMapaService(MetaMapaConfig config, WebClient.Builder webClientBuilder, IMetaMapaRepository metaMapaRepository){

         this.metaMapaRepository = metaMapaRepository;
         this.metaMapaConfig = config;
         this.webClient = webClientBuilder.build();
     }



     //SEGURAMENTE ESTA FUNCION SE SIMPLIFIQUE PERO POR EL MOMENTO LA DEJO ASI PARA YA TENER LA LOGICA HECHA
    public List<Hecho> obtenerHechosDeTodasLasInstancias() {
        return metaMapaConfig.getIntancias().stream() //Agarramos la lista de instancias y con esto empezamos a trabajar en cada una
                .flatMap(instancia -> {//Flatmap lo que ahce es UNIT las listas y que no quede una lista de listas
                    try {
                        return webClient.get()
                                .uri(instancia.getUrl() + "/hechos")
                                .retrieve()
                                .bodyToMono(DesastresNaturalesAPIHechosResponseDTO.class)//HACER UN REAFCTOR AL NOMBRE DE ESE DTO PARA PODER USARLO ACA TAMBIEN Y Q TENGA SENTDIO
                                .blockOptional() //Este block optional permite que si falla una instancia las demas sigan
                                .map(DesastresNaturalesAPIHechosResponseDTO::getHechosDTOS)
                                .map(this::convertirDTOsAHechos)
                                .orElse(Collections.emptyList())
                                .stream();
                    } catch (Exception e) {
                        log.error("Error en instancia {}: {}", instancia.getId(), e.getMessage());
                        return Stream.empty();
                    }
                })
                .collect(Collectors.toList());
    }

    //REPITO CODIGO CON EL DE LA API. REFACTORRR
    private List<Hecho> convertirDTOsAHechos(List<DesastresNaturalesAPIHechoDTO> dtos) {
        return dtos.stream()
                .map(dto -> Hecho.of(
                        dto.getId(), //ESTE ID LO VOY A TENER QUE MODIFICAR TODO
                        dto.getTitulo(),
                        dto.getDescripcion(),
                        dto.getCategoria(),
                        dto.getLatitud(),
                        dto.getLongitud(),
                        LocalDateTime.parse(dto.getFecha_hecho()),
                        false))
                .toList();
    }

    private void guardarHechosDeEnRepo(){
        metaMapaRepository.guardarHechos(this.obtenerHechosDeTodasLasInstancias());

    }



}
