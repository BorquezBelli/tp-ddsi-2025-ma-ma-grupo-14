package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.config.ServicioExternoConfig;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechosResponseServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import dds.ar.utn.proxy.services.IHechoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j //En teoria crea automaticamente un LOG
@Service
public class HechoService implements IHechoService {

    private final ServicioExternoConfig servicioExternoConfig;
    private final WebClient webClient;
    private final IHechoRepository hechoRepository;
    private Long ultimoID = 0L; //No le pongo mucha logica ya que ya se que el ID despues va a depender de la BD

    public HechoService(ServicioExternoConfig servicioExternoConfig, WebClient.Builder webClientBuilder, IHechoRepository hechoRepository) {
        this.webClient = webClientBuilder.build();
        this.servicioExternoConfig = servicioExternoConfig;
        this.hechoRepository = hechoRepository;
    }

    @Override
    public List<HechoOutputDTO> buscarTodos(){
        this.obtenerHechosDeTodasLasFuentes();
        return hechoRepository.findAll().stream().map(this::convertirHechosADTOs).toList();
    }

    //Me parece que voy a tener que separar la logica de obtencion. Lo dejo anotado porq por ahora no lo necesito porq son cambios chicos, pero si se agregan mas APIS probablemente lo tenga que separar
    private List<Hecho> obtenerHechosDeTodasLasFuentes() {
        return servicioExternoConfig.getIntancias().stream()
                .flatMap(instancia -> {
                    try {
                        return webClient.get()
                                .uri(construirUriParaInstancia(instancia))
                                .headers(headers -> {if ("apiDesastresNaturales".equals(instancia.getId())) {
                                        headers.set("Authorization", "Bearer " + instancia.getKey());}})
                                .retrieve()
                                .bodyToMono(HechosResponseServiciosExternosDTO.class)
                                .blockOptional()
                                .map(dto -> dto.getHechosDTOS().stream()
                                        .map(hechoDTO -> convertirDTOAHecho(hechoDTO, instancia.getId()))  // Convertir cada DTO a Hecho
                                        .collect(Collectors.toList()))
                                .orElse(Collections.emptyList())
                                .stream()
                                .map(this::persistirSiNoExiste);
                    } catch (Exception e) {
                        log.error("Error en instancia {}: {}", instancia.getId(), e.getMessage());
                        return Stream.empty();
                    }
                })
                .collect(Collectors.toList());
    }

    private String construirUriParaInstancia (ServicioExternoConfig.Instancia instancia){
        return instancia.getUrl() + ("apiDesastresNaturales".equals(instancia.getId()) ? "/desastres" : "/hechos");
    }


    private Hecho persistirSiNoExiste(Hecho hecho) {
        if (!hechoRepository.existsByIdOriginalAndFuente(hecho.getIdFuente())) {
            //En un futuro esto de asignar un ID entiendo que va a ir en el REPO.
            hecho.setIdSistema(generarNuevoId());
            hechoRepository.save(hecho);
        }
        return hecho;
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

    private Long generarNuevoId() {
        return ++ultimoID; // Incrementa y devuelve el valor
    }

    private HechoOutputDTO convertirHechosADTOs(Hecho hecho){
        HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
        hechoOutputDTO.setId(hecho.getIdSistema());
        hechoOutputDTO.setTitulo(hecho.getTitulo());
        hechoOutputDTO.setDescripcion(hecho.getDescripcion());
        hechoOutputDTO.setCategoria(hecho.getCategoria());
        hechoOutputDTO.setLatitud(hecho.getLatitud());
        hechoOutputDTO.setLongitud(hecho.getLongitud());
        hechoOutputDTO.setFecha(hecho.getFecha());
        hechoOutputDTO.setTipoContenidoMultimedia(hecho.getTipoContenidoMultimedia());
        hechoOutputDTO.setPath(hecho.getPath());
        hechoOutputDTO.setOrigen("Proxy");
        return hechoOutputDTO;
    }
}
