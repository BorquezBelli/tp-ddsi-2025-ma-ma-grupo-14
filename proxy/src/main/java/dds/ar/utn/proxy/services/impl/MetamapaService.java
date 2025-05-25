package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.config.MetamapaExternoConfig;
import dds.ar.utn.proxy.models.conversores.IConversorDTOAColeccion;
import dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.conversores.IConversorSolicitudADTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionMetamapaDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionResponseMetamapaDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechosResponseServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.output.SolicitudDeEliminacionOutputDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Filtro;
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
    private final IConversorDTOAHecho conversorDTOAHecho;
    private final IConversorDTOAColeccion conversorDTOAColeccion;
    private final IConversorSolicitudADTO conversorSolicitudADTO;

    public MetamapaService(MetamapaExternoConfig metamapaExternoConfig,
                           WebClient.Builder webClientBuilder,
                           IHechoRepository hechoRepository,
                           IConversorDTOAHecho conversorDTOAHecho,
                           IConversorDTOAColeccion conversorDTOAColeccion,
                           IConversorSolicitudADTO conversorSolicitudADTO) {
        this.webClient = webClientBuilder.build();
        this.metamapaExternoConfig = metamapaExternoConfig;
        this.hechoRepository = hechoRepository;
        this.conversorDTOAHecho = conversorDTOAHecho;
        this.conversorDTOAColeccion = conversorDTOAColeccion;
        this.conversorSolicitudADTO = conversorSolicitudADTO;
    }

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
                    .map(dto -> conversorDTOAHecho.convertirDTOAHecho(dto, instancia.getId()))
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

    @Override
    public List<Coleccion> buscarTodasLasColecciones(String nombreMetamapa){
        return webClient.get()
                .uri(this.urlBase(nombreMetamapa) + "/colecciones")
                .retrieve()
                .bodyToMono(ColeccionResponseMetamapaDTO.class)
                .map(coleccionResponseMetamapaDTO -> coleccionResponseMetamapaDTO.getColeccionesDTO()
                        .stream().map(conversorDTOAColeccion::convertirDTOAColeccion).toList())
                .block();
    }

    private String urlBase(String nombreMetamapa) {
        return metamapaExternoConfig.getIntancias().stream()
                .filter(instancia -> instancia.getId().equals(nombreMetamapa))//BUSCAR UNA MEJOR FORMA QUE EL ID NO SEA UN STRING CON EL NOMBRE
                .findFirst()
                .map(MetamapaExternoConfig.Instancia::getUrl)
                .orElse(null);
    }



    @Override
    public List<Hecho> buscarHechosDeColeccion(String nombreMetamapa, String identificador) {
        return webClient.get()
                .uri(this.urlBase(nombreMetamapa) + "/coleccion/{identificador}/hechos")//En teoria esto los asocia. Hay que probar.
                .retrieve()
                .bodyToMono(HechosResponseServiciosExternosDTO.class)
                .map(hechosResponseServiciosExternosDTO -> hechosResponseServiciosExternosDTO.getHechosDTOS()
                        .stream().map(hechoDTO -> this.conversorDTOAHecho.convertirDTOAHecho(hechoDTO, nombreMetamapa))
                        .map(hechoRepository::persistirHecho)
                        .filter(hecho -> !hecho.getEliminado())
                        .toList())
                .block();
    }

    //Deberia devolver una SolicitudDeEliminacion o el bool que me devuelve? CREO que el BOOL.
    //Atento para proximas entregas, para esta no es necesario detallar esto pero estar atento.
    @Override
    public SolicitudDeEliminacion enviarSolicitud(SolicitudDeEliminacion solicitudEliminacion) {
        Hecho hecho = this.hechoRepository.buscarPorId(solicitudEliminacion.getIdHecho());
        String nombreMetamapa = Arrays.stream(hecho.getIdFuente().split(":")).findFirst().orElse(null); //nunca deberia devolver null

        webClient.post()
                .uri(this.urlBase(nombreMetamapa) + "/solicitudes")
                .bodyValue(this.conversorSolicitudADTO.convertirSolicitudADTO(solicitudEliminacion))
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();

        return solicitudEliminacion;
    }


    @Override
    public List<Hecho> buscarTodosLosHechosFiltrando(Filtro filtro) {
        return metamapaExternoConfig.getIntancias().stream()
                .flatMap(instancia -> procesarInstanciaFiltrandoHechos(instancia,filtro))
                .filter(hecho -> !hecho.getEliminado())
                .collect(Collectors.toList());
    }

    private Stream<Hecho> procesarInstanciaFiltrandoHechos(MetamapaExternoConfig.Instancia instancia, Filtro filtro){
        try {
            List<HechoServiciosExternosDTO> hechosDTO = obtenerHechosfiltradosDesdeInstancia(instancia,filtro);
            return hechosDTO.stream()
                    .map(dto -> this.conversorDTOAHecho.convertirDTOAHecho(dto, instancia.getId()))
                    .map(hechoRepository::persistirHecho);
        } catch (Exception e) {
            log.error("Error en instancia {}: {}", instancia.getId(), e.getMessage());
            return Stream.empty();
        }
    }

    private List<HechoServiciosExternosDTO> obtenerHechosfiltradosDesdeInstancia(MetamapaExternoConfig.Instancia instancia, Filtro filtro) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(construirUriParaInstancia(instancia))
                        .queryParam("categoria", filtro.getCategoria())
                        .queryParam("fecha_reporte_desde", filtro.getFecha_reporte_desde())
                        .queryParam("fecha_reporte_hasta", filtro.getFecha_reporte_hasta())
                        .queryParam("fecha_acontecimiento_desde", filtro.getFecha_acontecimiento_desde())
                        .queryParam("fecha_acontecimiento_hasta", filtro.getFecha_acontecimiento_hasta())
                        .queryParam("ubicacion", filtro.getUbicacion()).build())
                .retrieve()
                .bodyToMono(HechosResponseServiciosExternosDTO.class)
                .blockOptional()
                .map(HechosResponseServiciosExternosDTO::getHechosDTOS)
                .orElse(Collections.emptyList());
    }





}
