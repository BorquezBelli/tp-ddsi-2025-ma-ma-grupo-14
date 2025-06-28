package dds.ar.utn.proxy.models.fuentes.impl;

import dds.ar.utn.proxy.config.FuentesConfig;
import dds.ar.utn.proxy.models.conversores.IConversorDTOAColeccion;
import dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.conversores.IConversorSolicitudADTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionResponseMetamapaDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechosResponseServiciosExternosDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;
import dds.ar.utn.proxy.models.fuentes.IFuenteAvanzada;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j //En teoria crea automaticamente un LOG
@Component
public class GestorMetamapa implements IFuenteAvanzada {
    private final WebClient webClient;
    private final FuentesConfig fuentesConfig;
    private final IHechoRepository hechoRepository;
    private final IConversorDTOAHecho conversorDTOAHecho;
    private final IConversorDTOAColeccion conversorDTOAColeccion;
    private final IConversorSolicitudADTO conversorSolicitudADTO;

    public GestorMetamapa(FuentesConfig fuentesConfig,
                          WebClient.Builder webClientBuilder,
                          IHechoRepository hechoRepository,
                          IConversorDTOAHecho conversorDTOAHecho,
                          IConversorDTOAColeccion conversorDTOAColeccion,
                          IConversorSolicitudADTO conversorSolicitudADTO) {
        this.webClient = webClientBuilder.build();
        this.fuentesConfig = fuentesConfig;
        this.hechoRepository = hechoRepository;
        this.conversorDTOAHecho = conversorDTOAHecho;
        this.conversorDTOAColeccion = conversorDTOAColeccion;
        this.conversorSolicitudADTO = conversorSolicitudADTO;
    }

    @Override
    public List<Hecho> buscarTodosLosHechos() {
        return fuentesConfig.getMetamapa().stream()
                .flatMap(this::procesarInstancia)
                .filter(hecho -> !hecho.getEliminado())
                .collect(Collectors.toList());
    }



    private Stream<Hecho> procesarInstancia(FuentesConfig.FuenteConfig instancia) {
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
    public List<Coleccion> buscarTodasLasColecciones(String idFuente){
        return webClient.get()
                .uri(this.urlBase(idFuente) + "/colecciones")
                .retrieve()
                .bodyToMono(ColeccionResponseMetamapaDTO.class)
                .map(coleccionResponseMetamapaDTO -> coleccionResponseMetamapaDTO.getColeccionesDTO()
                        .stream().map(conversorDTOAColeccion::convertirDTOAColeccion).toList())
                .block();
    }

    private String urlBase(String idFuente) {
        return fuentesConfig.getMetamapa().stream()
                .filter(instancia -> instancia.getId().equals(idFuente))//BUSCAR UNA MEJOR FORMA QUE EL ID NO SEA UN STRING CON EL NOMBRE
                .findFirst()
                .map(FuentesConfig.FuenteConfig::getUrl)
                .orElse(null);
    }



    @Override
    public List<Hecho> buscarHechosDeColeccion(String idFuente, String identificador) {
        return webClient.get()
                .uri(this.urlBase(idFuente) + "/coleccion/{identificador}/hechos")//En teoria esto los asocia. Hay que probar.
                .retrieve()
                .bodyToMono(HechosResponseServiciosExternosDTO.class)
                .map(hechosResponseServiciosExternosDTO -> hechosResponseServiciosExternosDTO.getHechosDTOS()
                        .stream().map(hechoDTO -> this.conversorDTOAHecho.convertirDTOAHecho(hechoDTO, idFuente))
                        .map(hechoRepository::persistirHecho)
                        .filter(hecho -> !hecho.getEliminado())
                        .toList())
                .block();
    }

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


    @Override
    public List<Hecho> buscarTodosLosHechosFiltrando(String nombreFuente, Filtro filtro) {
        return this.procesarInstanciaFiltrandoHechos(this.buscarMetamapaEspecifico(nombreFuente), filtro).toList();
    }

    private Stream<Hecho> procesarInstanciaFiltrandoHechos(FuentesConfig.FuenteConfig instancia, Filtro filtro){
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

    private List<HechoServiciosExternosDTO> obtenerHechosfiltradosDesdeInstancia(FuentesConfig.FuenteConfig instancia, Filtro filtro) {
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

    //No me convence pero por el momento lo dejo asi. Cuando tenga mas tiempo pienso una idea mejor
    @Override
    public List<Hecho> buscarTodosLosHechosDe(String tipoDeFuente) {
        if (tipoDeFuente.equals("METAMAPA")){
            return this.buscarTodosLosHechos();
        }else return List.of();
    }

    @Override
    public List<Hecho> buscarTodosLosHechosDeLaFuente(String tipoDeFuente, String idFuente) {
        if (tipoDeFuente.equals("METAMAPA")) {
            FuentesConfig.FuenteConfig instanciaObtenida = this.buscarMetamapaEspecifico(idFuente);
            if (instanciaObtenida != null) { //Este if es simplemente para chequear que encontro la instancia que se busca.
                return this.procesarInstancia(instanciaObtenida).toList();
            } else {
                log.error("No existe esa FUENTE de tipo METAMAPA");
                return null;
            }
        }
        return List.of();
    }

    private FuentesConfig.FuenteConfig buscarMetamapaEspecifico(String nombreMetamapa){
        return fuentesConfig.getMetamapa().stream().filter(instancia -> instancia.getId().equals(nombreMetamapa)).findFirst().orElse(null);
    }

}
