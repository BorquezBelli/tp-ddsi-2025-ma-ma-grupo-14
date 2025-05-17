package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.dtos.external.APIDesastresNaturales.DesastresNaturalesAPIHechoDTO;
import dds.ar.utn.proxy.models.dtos.external.APIDesastresNaturales.DesastresNaturalesAPIHechosResponseDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IDesastresNaturalesAPIRepository;
import dds.ar.utn.proxy.services.IDesastresNaturalesAPIService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DesastresNaturalesAPIService implements IDesastresNaturalesAPIService {

    private final IDesastresNaturalesAPIRepository desastresNaturalesAPIRepository;
    private final WebClient webClient;
    private final String apiKey;

    public DesastresNaturalesAPIService(
                                        WebClient.Builder webClientBuilder,
                                        IDesastresNaturalesAPIRepository desastresNaturalesAPIRepository,
                                        @Value("${api.desastresNaturales.url}") String urlBaseApi,
                                        @Value("${api.desastresNaturales.key}") String apiKey){

        this.desastresNaturalesAPIRepository = desastresNaturalesAPIRepository;
        this.apiKey = apiKey;
        this.webClient = webClientBuilder.baseUrl(urlBaseApi).build();
    }

    @Override
    public List<HechoOutputDTO> obtenerTodos(){
        this.guardarHechosDeAPIEnRepo();
        return desastresNaturalesAPIRepository.devolverTodos().stream().map(this::convertirHechosADTOs).toList();
    }


    private List<Hecho> obtenerHechosDeAPI(){
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/api/desastres").build())
                .header("Authorization",apiKey)
                .retrieve()
                .bodyToMono(DesastresNaturalesAPIHechosResponseDTO.class)
                .map(DesastresNaturalesAPIHechosResponseDTO::getHechosDTOS)
                .map(this::convertirDTOsAHechos)
                .block();
    }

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

    private void guardarHechosDeAPIEnRepo(){
        desastresNaturalesAPIRepository.guardarHechos(this.obtenerHechosDeAPI());
    }



    private HechoOutputDTO convertirHechosADTOs(Hecho hecho){
        HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
        hechoOutputDTO.setId(hecho.getId());
        hechoOutputDTO.setTitulo(hecho.getTitulo());
        hechoOutputDTO.setDescripcion(hecho.getDescripcion());
        hechoOutputDTO.setCategoria(hecho.getCategoria());
        hechoOutputDTO.setLatitud(hecho.getLatitud());
        hechoOutputDTO.setLongitud(hecho.getLongitud());
        hechoOutputDTO.setFecha(hecho.getFecha());
        return hechoOutputDTO;
    }

}
