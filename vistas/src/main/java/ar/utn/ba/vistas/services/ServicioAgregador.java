package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.controllers.auxiliares.FiltrosHechosAux;
import ar.utn.ba.vistas.dto.*;
import ar.utn.ba.vistas.services.internal.WebApiCallerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioAgregador {

    private static final Logger log = LoggerFactory.getLogger(ServicioAgregador.class);
    private final WebClient agregador;
    private final String url;
    private final WebApiCallerService webApiCallerService;

    public ServicioAgregador(
            WebApiCallerService webApiCallerService,
            @Value("${agregadorServiceUrl}") String url) {
        this.url = url;
        this.agregador = WebClient.builder().build();
        this.webApiCallerService = webApiCallerService;
    }

    public PaginaDeHechos pedirHechos(FiltrosHechosAux filtros) {
        return agregador.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/hechos")
                        .queryParamIfPresent("categoria", Optional.ofNullable(filtros.getCategoria()))
                        .queryParamIfPresent("provincia", Optional.ofNullable(filtros.getProvincia()))
                        .queryParamIfPresent("municipio", Optional.ofNullable(filtros.getMunicipio()))
                        .queryParamIfPresent("ciudad", Optional.ofNullable(filtros.getCiudad()))
                        .queryParamIfPresent("fechaMinima", Optional.ofNullable(filtros.getFechaMinima()))
                        .queryParamIfPresent("fechaMaxima", Optional.ofNullable(filtros.getFechaMaxima()))
                        .queryParamIfPresent("fechaCargaMinima", Optional.ofNullable(filtros.getFechaCargaMinima()))
                        .queryParamIfPresent("fechaCargaMaxima", Optional.ofNullable(filtros.getFechaCargaMaxima()))
                        .queryParamIfPresent("origen", Optional.ofNullable(filtros.getOrigen()))
                        .queryParam("page", filtros.getPage()) // page es un int, no necesita Optional
                        .build())
                .retrieve()
                .bodyToMono(PaginaDeHechos.class)
                .block(); // Bloqueante para simplicidad, considera usar reactivo si es necesario
    }

    public ColeccionNavegadaDTO navegarColeccion(String id,Long idFuenteProxy,FiltrosHechosAux filtros) {
        return agregador.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/colecciones/{id}")
                        .queryParamIfPresent("idFuenteProxy", Optional.ofNullable(idFuenteProxy))
                        .queryParamIfPresent("categoria", Optional.ofNullable(filtros.getCategoria()))
                        .queryParamIfPresent("provincia", Optional.ofNullable(filtros.getProvincia()))
                        .queryParamIfPresent("municipio", Optional.ofNullable(filtros.getMunicipio()))
                        .queryParamIfPresent("ciudad", Optional.ofNullable(filtros.getCiudad()))
                        .queryParamIfPresent("fechaMinima", Optional.ofNullable(filtros.getFechaMinima()))
                        .queryParamIfPresent("fechaMaxima", Optional.ofNullable(filtros.getFechaMaxima()))
                        .queryParamIfPresent("fechaCargaMinima", Optional.ofNullable(filtros.getFechaCargaMinima()))
                        .queryParamIfPresent("fechaCargaMaxima", Optional.ofNullable(filtros.getFechaCargaMaxima()))
                        .queryParamIfPresent("origen", Optional.ofNullable(filtros.getOrigen()))
                        .queryParam("page", filtros.getPage()) // page es un int, no necesita Optional
                        .build(id)
                )
                .retrieve()
                .bodyToMono(ColeccionNavegadaDTO.class)
                .block(); // Bloqueante para simplicidad, considera usar reactivo si es necesario
    }

    public CategoriasDTO pedirCategorias() {
        return agregador.get()
                .uri("/categorias")
                .retrieve()
                .bodyToMono(CategoriasDTO.class)
                .block();
    }

    public ProvinciasDTO pedirProvincias() {
        return agregador.get()
                .uri("/provincias")
                .retrieve()
                .bodyToMono(ProvinciasDTO.class)
                .block();
    }

    public MunicipiosDTO pedirMunicipios() {
        return agregador.get()
                .uri("/municipios")
                .retrieve()
                .bodyToMono(MunicipiosDTO.class)
                .block();
    }

    public CiudadesDTO pedirCiudades() {
        return agregador.get()
                .uri("/ciudades")
                .retrieve()
                .bodyToMono(CiudadesDTO.class)
                .block();
    }

    public OrigenesDTO pedirOrigenes() {
        return agregador.get()
                .uri("/origenes")
                .retrieve()
                .bodyToMono(OrigenesDTO.class)
                .block();
    }

    public ModosDeNavegacionDTO pedirModosDeNavegacion() {
        return agregador.get()
                .uri("/modosDeNavegacion")
                .retrieve()
                .bodyToMono(ModosDeNavegacionDTO.class)
                .block();
    }


    public PaginaColeccionesDTO mostrarColeccionesPaginadas(int pagina){return null;}

    public List<ColeccionListadaDTO> listarColecciones() {
        return null;
    }

    public SolicitudDTO buscarSolicitud(Long idSolicitud){return null;}

    public List<HechoReducidoMapaDTO> obtenerHechosReducidos(){
        return agregador.get()
                .uri("/hechosReducidos")//TODO fijarse en agregador
                .retrieve()
                .bodyToFlux(HechoReducidoMapaDTO.class)
                .collectList()
                .onErrorResume(e -> Mono.just(List.of()))
                .block();
    }

    public HechoDetalladoDTO obtenerHechoPorId(String id){
        return agregador.get()
                .uri(uriBuilder -> uriBuilder.path("/api/administrativa/hechos/{id}").build(id))
                .retrieve()
                .bodyToMono(HechoDetalladoDTO.class)
                .block();
    }
}
