package dds.ar.utn.proxy.models.fuentes.impl;

import dds.ar.utn.proxy.config.FuentesConfig;
import dds.ar.utn.proxy.models.conversores.IConversorDTOAColeccion;
import dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.conversores.IConversorSolicitudADTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionMetamapaDTO;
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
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
            return obtenerHechosDesdeInstancia(instancia).stream().peek(hechoServiciosExternosDTO -> hechoServiciosExternosDTO.setTipoFuente("METAMAPA"));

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
    public List<Hecho> buscarHechosDeColeccion(String idFuente, String identificador){ return List.of();}

    /*
    @Override
    public List<Hecho> buscarHechosDeColeccion(String idFuente, String identificador) {
        return webClient.get()
                .uri(this.urlBase(idFuente) + "/coleccion/{identificador}/hechos")//En teoria esto los asocia. Hay que probar.
                .retrieve()
                .bodyToMono(HechosResponseServiciosExternosDTO.class)
                .map(hechosResponseServiciosExternosDTO -> hechosResponseServiciosExternosDTO.getHechosDTOS()
                        .stream().map(hechoDTO -> this.conversorDTOAHecho.convertirDTOAHecho(hechoDTO, idFuente,"METAMAPA"))
                        .map(hechoRepository::persistirHecho)
                        .filter(hecho -> !hecho.getEliminado())
                        .toList())
                .block();
    }

     */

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
            log.error("Error en instancia {}: {}", instancia.getId(), e.getMessage());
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
            log.error("Error en instancia {}: {}", instancia.getId(), e.getMessage());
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

    @Override
    public List<Hecho> buscarTodosLosHechosFiltrando(String nombreFuente, Filtro filtro){return List.of();}

    /*
    @Override
    public List<Hecho> buscarTodosLosHechosFiltrando(String nombreFuente, Filtro filtro) {
        return this.procesarInstanciaFiltrandoHechos(this.buscarFuenteEspecifica(nombreFuente), filtro).toList();
    }

    private Stream<Hecho> procesarInstanciaFiltrandoHechos(FuentesConfig.FuenteConfig instancia, Filtro filtro){
        try {
            List<HechoServiciosExternosDTO> hechosDTO = obtenerHechosfiltradosDesdeInstancia(instancia,filtro);
            return hechosDTO.stream()
                    .map(dto -> this.conversorDTOAHecho.convertirDTOAHecho(dto, instancia.getId(),"METAMAPA"))
                    .map(hechoRepository::persistirHecho)
                    .filter(hecho -> !hecho.getEliminado());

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
     */


    //No me convence pero por el momento lo dejo asi. Cuando tenga mas tiempo pienso una idea mejor
    @Override
    public List<HechoServiciosExternosDTO> buscarTodosLosHechosDe(String tipoDeFuente) {
        if (tipoDeFuente.equals("METAMAPA")){
            return this.buscarTodosLosHechos();
        }else return List.of();
    }

    @Override
    public List<HechoServiciosExternosDTO> buscarTodosLosHechosDeLaFuente(String tipoDeFuente, String idFuente) {
        if (tipoDeFuente.equals("METAMAPA")) {
            FuentesConfig.FuenteConfig instanciaObtenida = this.buscarFuenteEspecifica(idFuente);
            if (instanciaObtenida != null) { //Este if es simplemente para chequear que encontro la instancia que se busca.
                return this.procesarInstancia(instanciaObtenida).toList();
            } else {
                log.error("No existe esa FUENTE de tipo METAMAPA");
                return null;
            }
        }
        return List.of();
    }

    private FuentesConfig.FuenteConfig buscarFuenteEspecifica(String nombreFuente){
        return fuentesConfig.getFuentes().stream().filter(instancia -> instancia.getId().equals(nombreFuente)).findFirst().orElse(null);
    }

}
