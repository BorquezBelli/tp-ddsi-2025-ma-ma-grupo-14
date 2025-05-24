package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.config.MetamapaExternoConfig;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionMetamapaDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionResponseMetamapaDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechosResponseServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.output.SolicitudDeEliminacionOutputDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import dds.ar.utn.proxy.services.IMetamapaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j //En teoria crea automaticamente un LOG
@Service
public class MetamapaService implements IMetamapaService {
    private final WebClient webClient;
    private final MetamapaExternoConfig metamapaExternoConfig;
    private final IHechoRepository hechoRepository;

    public MetamapaService(MetamapaExternoConfig metamapaExternoConfig, WebClient.Builder webClientBuilder, IHechoRepository hechoRepository) {
        this.webClient = webClientBuilder.build();
        this.metamapaExternoConfig = metamapaExternoConfig;
        this.hechoRepository = hechoRepository;
    }

    //PENSAR EN HACER USAR EL PATRON TEMPLATE METOD CON APIService
    @Override
    public List<Hecho> buscarTodosLosHechos() {
        return metamapaExternoConfig.getIntancias().stream()
                .flatMap(this::procesarInstancia)
                .filter(hecho -> !hecho.getEliminado())
                .collect(Collectors.toList());
    }

    private Stream<Hecho> procesarInstancia(MetamapaExternoConfig.Instancia instancia) {
        try {
            List<HechoServiciosExternosDTO> hechosDTO = obtenerHechosDesdeInstancia(instancia);
            return hechosDTO.stream()
                    .map(dto -> convertirDTOAHecho(dto, instancia.getId()))
                    .map(hechoRepository::persistirHecho);
        } catch (Exception e) {
            log.error("Error en instancia {}: {}", instancia.getId(), e.getMessage());
            return Stream.empty();
        }
    }

    private List<HechoServiciosExternosDTO> obtenerHechosDesdeInstancia(MetamapaExternoConfig.Instancia instancia) {
        return webClient.get()
                .uri(construirUriParaInstancia(instancia))
                .retrieve()
                .bodyToMono(HechosResponseServiciosExternosDTO.class)
                .blockOptional()
                .map(HechosResponseServiciosExternosDTO::getHechosDTOS)
                .orElse(Collections.emptyList());
    }

    private String construirUriParaInstancia (MetamapaExternoConfig.Instancia instancia){
        return instancia.getUrl() + "/hechos";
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
    public List<Coleccion> buscarTodasLasColecciones(String nombreMetamapa) {
        return webClient.get()
                .uri(this.urlBase(nombreMetamapa) + "/colecciones")
                .retrieve()
                .bodyToMono(ColeccionResponseMetamapaDTO.class)
                .map(coleccionResponseMetamapaDTO -> coleccionResponseMetamapaDTO.getColeccionesDTO()
                        .stream().map(this::convertirDTOAColeccion).toList())
                .block();
    }

    private String urlBase(String nombreMetamapa) {
        return metamapaExternoConfig.getIntancias().stream()
                .filter(instancia -> instancia.getId().equals(nombreMetamapa))
                .findFirst()
                .map(MetamapaExternoConfig.Instancia::getUrl)
                .orElse(null);
    }

    private Coleccion convertirDTOAColeccion(ColeccionMetamapaDTO dto){
        return Coleccion.of(
                dto.getTitulo(),
                dto.getDescripcion(),
                dto.getHandle());
    }



    @Override
    public List<Hecho> buscarHechosDeColeccion(String nombreMetamapa, String identificador) {
        return webClient.get()
                .uri(this.urlBase(nombreMetamapa) + "/coleccion/{identificador}/hechos")//En teoria esto los asocia. Hay que probar.
                .retrieve()
                .bodyToMono(HechosResponseServiciosExternosDTO.class)
                .map(hechosResponseServiciosExternosDTO -> hechosResponseServiciosExternosDTO.getHechosDTOS()
                        .stream().map(hechoDTO -> this.convertirDTOAHecho(hechoDTO, nombreMetamapa)).toList())
                .block();
    }

    @Override
    public boolean enviarSolicitud(SolicitudDeEliminacion solicitudEliminacion) {
        Hecho hecho = this.hechoRepository.buscarPorId(solicitudEliminacion.getIdHecho());
        String nombreMetamapa = Arrays.stream(hecho.getIdFuente().split(":")).findFirst().orElse(null); //nunca deberia devolver null

        return webClient.post()
                .uri(this.urlBase(nombreMetamapa) + "/solicitudes")
                .bodyValue(this.convertirSolicitudADTO(solicitudEliminacion))
                .retrieve()
                .bodyToMono(Boolean.class)
                .blockOptional()
                .orElse(false);
    }

    private SolicitudDeEliminacionOutputDTO convertirSolicitudADTO(SolicitudDeEliminacion solicitudDeEliminacion){
        SolicitudDeEliminacionOutputDTO solicitudDeEliminacionOutputDTO = new SolicitudDeEliminacionOutputDTO();
        solicitudDeEliminacionOutputDTO.setIdHecho(solicitudDeEliminacion.getIdHecho());
        solicitudDeEliminacionOutputDTO.setJustificacion(solicitudDeEliminacion.getJustificacion());
        return solicitudDeEliminacionOutputDTO;
    }

    @Override
    public List<Hecho> buscarTodosLosHechosFiltrando(String categoria,
                                                     String fecha_reporte_desde,
                                                     String fecha_reporte_hasta,
                                                     String fecha_acontecimiento_desde,
                                                     String fecha_acontecimiento_hasta,
                                                     String ubicacion) {
        return metamapaExternoConfig.getIntancias().stream()
                .flatMap(instancia -> procesarInstanciaFiltrandoHechos(instancia,categoria,fecha_reporte_desde,fecha_reporte_hasta,fecha_acontecimiento_desde,fecha_acontecimiento_hasta,ubicacion))
                .filter(hecho -> !hecho.getEliminado())
                .collect(Collectors.toList());
    }

    private Stream<Hecho> procesarInstanciaFiltrandoHechos(MetamapaExternoConfig.Instancia instancia,
                                                           String categoria,
                                                           String fecha_reporte_desde,
                                                           String fecha_reporte_hasta,
                                                           String fecha_acontecimiento_desde,
                                                           String fecha_acontecimiento_hasta,
                                                           String ubicacion){
        try {
            List<HechoServiciosExternosDTO> hechosDTO = obtenerHechosfiltradosDesdeInstancia(instancia,categoria,fecha_reporte_desde,fecha_reporte_hasta,fecha_acontecimiento_desde,fecha_acontecimiento_hasta,ubicacion);
            return hechosDTO.stream()
                    .map(dto -> convertirDTOAHecho(dto, instancia.getId()))
                    .map(hechoRepository::persistirHecho);
        } catch (Exception e) {
            log.error("Error en instancia {}: {}", instancia.getId(), e.getMessage());
            return Stream.empty();
        }
    }

    private List<HechoServiciosExternosDTO> obtenerHechosfiltradosDesdeInstancia(MetamapaExternoConfig.Instancia instancia,
                                                                                 String categoria,
                                                                                 String fecha_reporte_desde,
                                                                                 String fecha_reporte_hasta,
                                                                                 String fecha_acontecimiento_desde,
                                                                                 String fecha_acontecimiento_hasta,
                                                                                 String ubicacion) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(construirUriParaInstancia(instancia))
                        .queryParam("fecha_reporte_desde", fecha_reporte_desde)
                        .queryParam("fecha_reporte_hasta", fecha_reporte_hasta)
                        .queryParam("fecha_acontecimiento_desde", fecha_acontecimiento_desde)
                        .queryParam("fecha_acontecimiento_hasta", fecha_acontecimiento_hasta)
                        .queryParam("ubicacion", ubicacion).build())
                .retrieve()
                .bodyToMono(HechosResponseServiciosExternosDTO.class)
                .blockOptional()
                .map(HechosResponseServiciosExternosDTO::getHechosDTOS)
                .orElse(Collections.emptyList());
    }





}
