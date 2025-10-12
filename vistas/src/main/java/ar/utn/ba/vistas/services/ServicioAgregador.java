package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.controllers.auxiliares.FiltrosHechosAux;
import ar.utn.ba.vistas.dto.*;
import ar.utn.ba.vistas.services.internal.WebApiCallerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.util.UriBuilder;
import org.springframework.web.util.UriComponentsBuilder;
import reactor.core.publisher.Mono;

import java.net.URL;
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
        this.agregador = WebClient.builder()
                .baseUrl(this.url)
                .build();
        this.webApiCallerService = webApiCallerService;
    }


    public PaginaDeHechos pedirHechos(FiltrosHechosAux filtros) {

        return agregador.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/hechos")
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
                .block();
        //esta bien que no se pida con autenticacion, ya que no se necesita autenticacion para ver hechos
    }

    public ColeccionNavegadaDTO navegarColeccion(String id,Long idFuenteProxy,FiltrosHechosAux filtros) {
        return agregador.get()
                .uri(uriBuilder -> uriBuilder

                        .path("/api/colecciones/{id}")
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

        //esta bien que no se pida con autenticacion, ya que no se necesita autenticacion para navegar coleccion
    }

    public FormularioColeccionDTO obtenerColeccion(Long id) {
        return agregador
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/colecciones/{id}")
                        .build(id)
                )
                .retrieve()
                .bodyToMono(FormularioColeccionDTO.class)
                .block();

        //todo throw NotFoundException si no encontro la coleccion
    }

    public CategoriasDTO pedirCategorias() {
        return agregador.get()
                .uri("/api/categorias")
                .retrieve()
                .bodyToMono(CategoriasDTO.class)
                .block();
    }

    public ProvinciasDTO pedirProvincias() {
        return agregador.get()
                .uri("/api/provincias")
                .retrieve()
                .bodyToMono(ProvinciasDTO.class)
                .block();
    }

    public MunicipiosDTO pedirMunicipios() {
        return agregador.get()
                .uri("/api/municipios")
                .retrieve()
                .bodyToMono(MunicipiosDTO.class)
                .block();
    }

    public CiudadesDTO pedirCiudades() {
        return agregador.get()
                .uri("/api/ciudades")
                .retrieve()
                .bodyToMono(CiudadesDTO.class)
                .block();
    }

    public OrigenesDTO pedirOrigenes() {
        return agregador.get()
                .uri("/api/origenes")
                .retrieve()
                .bodyToMono(OrigenesDTO.class)
                .block();
    }

    public ListaFuentesDTO pedirFuentes() {
        return agregador.get()
                .uri("/api/fuentes")
                .retrieve()
                .bodyToMono(ListaFuentesDTO.class)
                .block();
    }

    public void crearColeccion(FormularioColeccionDTO formularioColeccionDTO) {
        try {
            agregador
                    .post()
                    .uri("/api/colecciones")
                    .bodyValue(formularioColeccionDTO)
                    .retrieve()
                    .toBodilessEntity()
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Hubo un error al crear la colección (en Agregador)", e);
        } catch (Exception e) {
            throw new RuntimeException("Hubo un error inesperado al crear la colección.", e);
        }
        // todo que la excepcion sea personalizada por si se hubo error de conexion, analiza posibles errores al crear coleccion

    }

    public void actualizarColeccion(FormularioColeccionDTO formularioColeccionDTO) {
        Long id = formularioColeccionDTO.getIdDeColeccion();
        if (id == null) {
            throw new IllegalArgumentException("El id de la coleccion a actualizar es nulo.");
        }
        try {
            agregador
                    .put()
                    .uri(uriBuilder -> uriBuilder
                            .path("/api/colecciones/{id}")
                            .build(id)
                    )
                    .bodyValue(formularioColeccionDTO)
                    .retrieve()
                    .toBodilessEntity()
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Hubo al actualizar la colección (en Agregador).", e);
        } catch (Exception e) {
            throw new RuntimeException("Hubo inesperado al actualizar la colección", e);
        }

        //todo manejar excepciones personalizadas
    }

    public void eliminarColeccion(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id de la coleccion a eliminar es nulo.");
        }
        try {
            agregador
                    .delete()
                    .uri(uriBuilder -> uriBuilder
                            .path("/api/colecciones/{id}")
                            .build(id)
                    )
                    .retrieve()
                    .toBodilessEntity()
                    .block();

        } catch (WebClientResponseException e) {
            throw new RuntimeException("Hubo un error al eliminar la colección (en Agregador).", e);
        } catch (Exception e) {
            throw new RuntimeException("Hubo un error inesperado al eliminar la colección", e);
        }
    }

    public PaginaDeColeccionesDTO mostrarColeccionesPaginadas(int pagina){
        return agregador.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/colecciones")
                        .queryParam("pagina", pagina)
                        .build())
                .retrieve()
                .bodyToMono(PaginaDeColeccionesDTO.class)
                .block();
    }

    public List<HechoReducidoMapaDTO> obtenerHechosReducidos(){
        return agregador.get()
                .uri("/api/hechosReducidos") //TODO esta URL es la usada para el MOCK, despues hay q verlo bien en agregador
                .retrieve()
                .bodyToFlux(HechoReducidoMapaDTO.class)
                .collectList()
                .onErrorResume(e -> Mono.just(List.of()))
                .block();
    }

    public HechoDetalladoDTO pedirHechoPorId(String id, Integer idFuenteProxy) {
        String uri = UriComponentsBuilder
                .fromHttpUrl(url)
                .path("/api/hechos/{id}")
                .queryParamIfPresent("idFuenteProxy", Optional.ofNullable(idFuenteProxy))
                .build(id)
                .toString();

        log.info(">>> Llamando agregador: {}", uri);

        return agregador.get()
                .uri(uri)                      // <-- ABSOLUTA, no relativa
                .retrieve()
                .bodyToMono(HechoDetalladoDTO.class)
                .block();

        // todo throw exception si no el agregador no devuelve el hecho
    }



    public PaginaDeSolicitudesDTO mostrarSolicitudesPaginadas(int pagina){

        String uri = UriComponentsBuilder.fromUriString(url)
                .path("/api/solicitudesDeEliminacion")
                .queryParam("page", pagina) // page es un int, no necesita Optional
                .build()
                .toUriString(); // Convertir a String


        return webApiCallerService.get(uri, PaginaDeSolicitudesDTO.class); //peticion autenticada
    }

    public SolicitudDTO evaluarSolicitud(Long id, Boolean evaluacion, String nombreEvaluador){

        EvaluacionDeHechoDTO evaluacionDeHechoDTO = new EvaluacionDeHechoDTO();
        evaluacionDeHechoDTO.setEvaluacion(evaluacion);
        evaluacionDeHechoDTO.setNombreEvaluador(nombreEvaluador);

        String uri = UriComponentsBuilder.fromUriString(url)
                .path("/api/solicitudesDeEliminacion/"+id)
                .build()
                .toUriString(); // Convertir a String

        SolicitudDTO response = webApiCallerService.put(uri, evaluacionDeHechoDTO, SolicitudDTO.class);

        if (response == null) {
            throw new RuntimeException("Error al evaluar solicitud de eliminación");
        }

        return response;

    }

    public SolicitudDTO pedirSolicitud(Long id){

        String uri = UriComponentsBuilder.fromUriString(url)
                .path("/api/solicitudesDeEliminacion/"+id)
                .build()
                .toUriString(); // Convertir a String

        return webApiCallerService.get(uri, SolicitudDTO.class);
    }

    public void crearSolicitudDeEliminacion(String idHecho, String justificacion) {
        CrearSolicitudDTO solicitudDTO = new CrearSolicitudDTO(idHecho, justificacion);
        agregador
                .post()
                .uri("/api/solicitudesDeEliminacion")
                .bodyValue(solicitudDTO)
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    public List<HechoListadoDTO> obtenerHechosDestacados() {
        return agregador.get()
                .uri(uriBuilder -> uriBuilder
                        //todo parte del Agregador
                        .path("/api/hechos/destacados")
                        .build())
                .retrieve()
                .bodyToFlux(HechoListadoDTO.class) // Asumo que devuelve una lista directa
                .collectList()
                .block();
    }

    public List<ColeccionListadaDTO> obtenerColeccionesDestacadas() {
        return agregador.get()
                .uri(uriBuilder -> uriBuilder
                        //todo parte del Agregador
                        .path("/api/colecciones/destacadas")
                        .build())
                .retrieve()
                .bodyToFlux(ColeccionListadaDTO.class)
                .collectList()
                .block();
    }


}
