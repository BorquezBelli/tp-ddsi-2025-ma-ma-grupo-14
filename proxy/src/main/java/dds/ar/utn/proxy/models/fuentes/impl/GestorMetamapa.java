package dds.ar.utn.proxy.models.fuentes.impl;

import dds.ar.utn.proxy.config.FuentesConfig;
import dds.ar.utn.proxy.models.conversores.IConversorDTOAColeccion;
import dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.conversores.IConversorSolicitudADTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionMetamapaDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionResponseMetamapaDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechosResponseServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;
import dds.ar.utn.proxy.models.fuentes.IFuenteAvanzada;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j //En teoria crea automaticamente un LOG
@Component
public class GestorMetamapa implements IFuenteAvanzada {
    private final WebClient webClient;
    private final FuentesConfig fuentesConfig;
    private final IHechoRepository hechoRepository;

    @Autowired
    private IConversorDTOAHecho conversorDTOAHecho;
    @Autowired
    private IConversorDTOAColeccion conversorDTOAColeccion;
    @Autowired
    private IConversorSolicitudADTO conversorSolicitudADTO;

    public GestorMetamapa(FuentesConfig fuentesConfig,
                          WebClient.Builder webClientBuilder,
                          IHechoRepository hechoRepository){
        this.webClient = webClientBuilder.build();
        this.fuentesConfig = fuentesConfig;
        this.hechoRepository = hechoRepository;

    }



    @Override
    public List<HechoServiciosExternosDTO>  buscarTodosLosHechos() {
        return fuentesConfig.getFuentes().stream()
                .filter(fuenteConfig -> fuenteConfig.getTipo().equals("METAMAPA"))
                .flatMap(this::procesarInstancia)
                .collect(Collectors.toList());
    }



    private Stream<HechoServiciosExternosDTO> procesarInstancia(FuentesConfig.FuenteConfig instancia) {
        try {
            return obtenerHechosDesdeInstancia(instancia).stream().peek(hechoServiciosExternosDTO -> hechoServiciosExternosDTO.setOrigen("METAMAPA"));

        } catch (Exception e) {
            log.error("(buscarTodosLosHechos:Gestor Metamapa)Error en instancia {}: {}", instancia.getId(), e.getMessage());
            return Stream.empty();
        }
    }

    private List<HechoServiciosExternosDTO> obtenerHechosDesdeInstancia(FuentesConfig.FuenteConfig instancia) {
        return webClient.get()
                .uri(construirUriParaInstancia(instancia))
                .retrieve()
                .bodyToMono(HechosResponseServiciosExternosDTO.class)
                .blockOptional()
                .map(HechosResponseServiciosExternosDTO::getHechosDTOS)
                .orElse(Collections.emptyList());
    }

    private String construirUriParaInstancia (FuentesConfig.FuenteConfig instancia){
        return instancia.getUrl() + "/hechos";
    }


    @Override
    public List<ColeccionMetamapaDTO> buscarTodasLasColecciones() {
        return fuentesConfig.getFuentes().stream()
                .filter(fuente -> fuente.getTipo().equals("METAMAPA"))
                .flatMap(this::procesarInstanciaColecciones)
                .collect(Collectors.toList());
    }


    private Stream<ColeccionMetamapaDTO> procesarInstanciaColecciones(FuentesConfig.FuenteConfig instancia) {
        try {
            return obtenerColeccionesDe(instancia).stream()
                    .peek(coleccionMetamapaDTO -> coleccionMetamapaDTO.setIdFuente(instancia.getId()));
        }catch (Exception e) {
            log.error("(buscarTodasLasColecciones:GestorMetamapa)Error en instancia {}: {}", instancia.getId(), e.getMessage());
            return Stream.empty();
        }
    }

    private List<ColeccionMetamapaDTO> obtenerColeccionesDe(FuentesConfig.FuenteConfig instancia) {
        return webClient.get()
                .uri(instancia.getUrl() + "/api/administrativa/colecciones")
                .retrieve()
                .bodyToFlux(ColeccionMetamapaDTO.class)
                .collectList()
                .block();
    }

    @Override
    public List<ColeccionMetamapaDTO> buscarColeccionesActualizadasEn(String fechaActualizacion) {
        return fuentesConfig.getFuentes().stream()
                .filter(fuente -> fuente.getTipo().equals("METAMAPA"))
                .flatMap(instancia -> this.procesarInstanciaColeccionesActualizadas(instancia,fechaActualizacion))
                .collect(Collectors.toList());
    }



    private Stream<ColeccionMetamapaDTO> procesarInstanciaColeccionesActualizadas(FuentesConfig.FuenteConfig instancia, String fechaActualizacion) {
        try {
            return obtenerColeccionesActualizadas(instancia,fechaActualizacion).stream();
        }catch (Exception e){
            log.error("(buscarTodasLasColeccionesActualizadas:GestorMetamapa)Error en instancia {}: {}", instancia.getId(), e.getMessage());
            return Stream.empty();
        }
    }

    private List<ColeccionMetamapaDTO> obtenerColeccionesActualizadas(FuentesConfig.FuenteConfig instancia, String fechaActualizacion) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(instancia.getUrl() + "/api/metamapa/colecciones")
                        .queryParam("fechaLimiteCambioDeContenido",fechaActualizacion)
                        .build())
                .retrieve()
                .bodyToFlux(ColeccionMetamapaDTO.class)
                .collectList()
                .block();
    }



    @Override
    public SolicitudDeEliminacion enviarSolicitud(SolicitudDeEliminacion solicitudEliminacion){return solicitudEliminacion;}

    @Override
    public List<HechoServiciosExternosDTO> buscarTodosLosHechosActualizadosEn(String fechaActualizacion) {
        return fuentesConfig.getFuentes().stream()
                .filter(fuenteConfig -> fuenteConfig.getTipo().equals("METAMAPA"))
                .flatMap(instancia -> this.procesarInstanciaHechosActualizados(instancia, fechaActualizacion))
                .toList();
    }
    private Stream<HechoServiciosExternosDTO> procesarInstanciaHechosActualizados(FuentesConfig.FuenteConfig instancia, String fechaActualizacion) {
        try {
            return obtenerHechosActualizadosDesdeInstancia(instancia,fechaActualizacion).stream().peek(hechoServiciosExternosDTO -> hechoServiciosExternosDTO.setOrigen("METAMAPA"));
        }catch (Exception e){
            log.error("(buscarTodosLosHechosActualizados:GestorMetamapa)Error en instancia {}: {}", instancia.getId(), e.getMessage());
            return Stream.empty();
        }
    }

    private List<HechoServiciosExternosDTO> obtenerHechosActualizadosDesdeInstancia(FuentesConfig.FuenteConfig instancia, String fechaActualizacion) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(construirUriParaInstancia(instancia))
                        .queryParam("fechaActualizacion", fechaActualizacion)
                        .build())
                .retrieve()
                .bodyToMono(HechosResponseServiciosExternosDTO.class)
                .blockOptional()
                .map(HechosResponseServiciosExternosDTO::getHechosDTOS)
                .orElse(Collections.emptyList());
    }

    @Override
    public List<HechoOutputDTO> navegarColeccion(String idMetamapa, String modoDeNavegacion, Filtro filtro) {
        FuentesConfig.FuenteConfig metamapaAConsultar = fuentesConfig.getFuentes().stream()
                .filter(fuente -> fuente.getId().equals(idMetamapa)).findFirst().orElse(null);

        try {
            return webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            //Esto es medio negrada pero bueno
                            .path(metamapaAConsultar.getUrl() + "/colecciones/{id}/hechos")
                            .queryParamIfPresent("categoria", Optional.ofNullable(filtro.getCategoria()))
                            .queryParamIfPresent("ciudad", Optional.ofNullable(filtro.getCiudad()))
                            .queryParamIfPresent("municipio", Optional.ofNullable(filtro.getMunicipio()))
                            .queryParamIfPresent("provincia", Optional.ofNullable(filtro.getProvincia()))
                            .queryParamIfPresent("fechaAcontecimientoDesde", Optional.ofNullable(filtro.getFechaAcontecimientoDesde()))
                            .queryParamIfPresent("fechaAcontecimientoHasta", Optional.ofNullable(filtro.getFechaAcontecimientoHasta()))
                            .queryParamIfPresent("fechaReporteDesde", Optional.ofNullable(filtro.getFechaReporteDesde()))
                            .queryParamIfPresent("fechaReporteHasta", Optional.ofNullable(filtro.getFechaReporteHasta()))
                            .queryParamIfPresent("tipoDeOrigen", Optional.ofNullable(filtro.getTipoDeOrigen()))
                            .queryParam("modoDeNavegacion", modoDeNavegacion)
                            .build(idMetamapa))
                    .retrieve()
                    .bodyToFlux(HechoOutputDTO.class)
                    .collectList()
                    .block();
        }catch (Exception e){
            log.error("(navegarColeccion:GestorMetamapa)Error en instancia: {}", e.getMessage());
            return Collections.emptyList();
            }
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosFiltrando(Filtro filtro) {
        return fuentesConfig.getFuentes().stream()
                .filter(fuenteConfig -> fuenteConfig.getTipo().equals("METAMAPA"))
                .flatMap(fuenteConfig -> this.procesarInstanciaHechosFiltrados(fuenteConfig, filtro))
                .collect(Collectors.toList());
    }

    private Stream<HechoOutputDTO> procesarInstanciaHechosFiltrados(FuentesConfig.FuenteConfig fuenteConfig, Filtro filtro) {
        try {
            return obtenerHechosFiltradosDesdeInstancia(fuenteConfig, filtro).stream().peek(hechoOutputDTO -> hechoOutputDTO.setTipoDeFuente("METAMAPA"));
        }catch (Exception e){
            log.error("(buscarTodosLosHechosFiltrando:Gestor Metamapa)Error en instancia {}: {}", fuenteConfig.getId(), e.getMessage());
            return Stream.empty();
        }
    }

    private List<HechoOutputDTO> obtenerHechosFiltradosDesdeInstancia(FuentesConfig.FuenteConfig instancia, Filtro filtro) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(instancia.getUrl() + "/api/metamapa/hechos")
                        .queryParamIfPresent("categoria", Optional.ofNullable(filtro.getCategoria()))
                        .queryParamIfPresent("ciudad", Optional.ofNullable(filtro.getCiudad()))
                        .queryParamIfPresent("municipio", Optional.ofNullable(filtro.getMunicipio()))
                        .queryParamIfPresent("provincia", Optional.ofNullable(filtro.getProvincia()))
                        .queryParamIfPresent("fechaAcontecimientoDesde", Optional.ofNullable(filtro.getFechaAcontecimientoDesde()))
                        .queryParamIfPresent("fechaAcontecimientoHasta", Optional.ofNullable(filtro.getFechaAcontecimientoHasta()))
                        .queryParamIfPresent("fechaReporteDesde", Optional.ofNullable(filtro.getFechaReporteDesde()))
                        .queryParamIfPresent("fechaReporteHasta", Optional.ofNullable(filtro.getFechaReporteHasta()))
                        .queryParamIfPresent("tipoDeOrigen", Optional.ofNullable(filtro.getTipoDeOrigen()))
                        .build())
                .retrieve()
                .bodyToFlux(HechoOutputDTO.class)
                .collectList()
                .block();
    }


}

    /*
    //Deberia devolver una SolicitudDeEliminacion o el bool que me devuelve? CREO que el BOOL.
    //Atento para proximas entregas, para esta no es necesario detallar esto pero estar atento.
    @Override
    public SolicitudDeEliminacion enviarSolicitud(SolicitudDeEliminacion solicitudEliminacion) {
        Hecho hecho = this.hechoRepository.buscarPorId(solicitudEliminacion.getIdHecho());//nunca deberia devolver null

        webClient.post()
                .uri(this.urlBase(hecho.getIdDeLaFuente()) + "/solicitudes")
                .bodyValue(this.conversorSolicitudADTO.convertirSolicitudADTO(solicitudEliminacion))
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();

        return solicitudEliminacion;
    }

     */




