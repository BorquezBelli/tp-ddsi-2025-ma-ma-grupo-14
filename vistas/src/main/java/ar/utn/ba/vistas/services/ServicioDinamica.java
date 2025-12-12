package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.dto.EvaluacionDeSolicitudEdicionDTO;
import ar.utn.ba.vistas.dto.HechoDetalladoDTO;
import ar.utn.ba.vistas.dto.SolicitudModificacionDTO;
import ar.utn.ba.vistas.dto.SolicitudModificacionListadaDTO;
import ar.utn.ba.vistas.services.internal.WebApiCallerService;
import ar.utn.ba.vistas.services.storage.StoredMedia;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ServicioDinamica {

    private static final Logger log = LoggerFactory.getLogger(ServicioDinamica.class);
    private final WebClient dinamicas;
    private final String url;
    private final WebApiCallerService webApiCallerService;
    private final ObjectMapper objectMapper;

    public ServicioDinamica(
            WebApiCallerService webApiCallerService,
            ObjectMapper objectMapper,
            @Value("${dinamicasServiceUrl}") String url) {
        this.url = url;
        this.dinamicas = WebClient.builder().build();
        this.webApiCallerService = webApiCallerService;
        this.objectMapper = objectMapper;
    }

    public HechoDetalladoDTO crearHecho(HechoDetalladoDTO dto, List<StoredMedia> media) {
        // Validaciones mínimas
        if (dto == null) throw new IllegalArgumentException("DTO nulo");
        if (dto.getTitulo() == null || dto.getTitulo().trim().isEmpty()) throw new IllegalArgumentException("Título requerido");
        if (dto.getCategoria() == null || dto.getCategoria().trim().isEmpty()) throw new IllegalArgumentException("Categoría requerida");
        if (dto.getFechaAcontecimiento() == null) throw new IllegalArgumentException("Fecha de acontecimiento requerida");

        Map<String, Object> payload = new HashMap<>();
        payload.put("titulo", dto.getTitulo());
        payload.put("descripcion", dto.getDescripcion());
        payload.put("categoria", dto.getCategoria());
        payload.put("latitud", dto.getLatitud());
        payload.put("longitud", dto.getLongitud());
        payload.put("provincia", dto.getProvincia());
        payload.put("municipio", dto.getMunicipio());
        payload.put("ciudad", dto.getCiudad());
        payload.put("idContribuyente", dto.getIdContribuyente()); // puede ser null
        payload.put("eliminado", Boolean.FALSE);
        payload.put("fechaAcontecimiento", dto.getFechaAcontecimiento());
        //payload.put("fechaReporte", LocalDate.now().toString());

        // se usa un payload para el dto de dinamicas, o conviene hacer otro DTO?
        List<Map<String, Object>> multimedia = (media == null ? List.<StoredMedia>of() : media)
                .stream()
                .map(m -> {
                    Map<String, Object> mm = new HashMap<>();
                    mm.put("tipo", m.getTipo());
                    mm.put("path", m.getUrl());
                    mm.put("nombre", m.getNombre());
                    return mm;
                })
                .collect(Collectors.toList());
        payload.put("multimedia", multimedia);



        // Dinamicas retorna HechoOutputDTO
        HechoDetalladoDTO response = webApiCallerService.postNoAuth(url+"/api/hechos/contribuyente/crear", payload, HechoDetalladoDTO.class);
        if (response == null) {
            throw new RuntimeException("Error al crear Hecho en el servicio de Dinámicas");
        }

        // DEBUG
        try {
            String json = objectMapper.writeValueAsString(payload);
            log.info("JSON enviado a Dinámicas POST {}/crear: {}", url, json);
        } catch (JsonProcessingException e) {
            log.warn("No se pudo serializar el payload a JSON", e);
        }
        return response;
    }

    public List<HechoDetalladoDTO> obtenerHechosPorIdContribuyente(Long id) {
        String endpoint = url + "/api/hechos/contribuyente/" + id;
        return webApiCallerService.getList(endpoint, HechoDetalladoDTO.class);
    }

    public HechoDetalladoDTO obtenerHechoPorId(Long id) {
        String endpoint = url + "/" + id; // en el medio decía agregador
        HechoDetalladoDTO hecho = webApiCallerService.get(endpoint, HechoDetalladoDTO.class);
        return hecho;
        //return webApiCallerService.get(endpoint, HechoDetalladoDTO.class);
    }

    public HechoDetalladoDTO modificarHecho(HechoDetalladoDTO dto, List<StoredMedia> media){

        Map<String, Object> payload = new HashMap<>();
        payload.put("titulo", dto.getTitulo());
        payload.put("descripcion", dto.getDescripcion());
        payload.put("categoria", dto.getCategoria());
        payload.put("latitud", dto.getLatitud());
        payload.put("longitud", dto.getLongitud());
        payload.put("provincia", dto.getProvincia());
        payload.put("municipio", dto.getMunicipio());
        payload.put("ciudad", dto.getCiudad());
        payload.put("idContribuyente", dto.getIdContribuyente()); // puede ser null
        payload.put("eliminado", Boolean.FALSE);
        payload.put("fechaAcontecimiento", dto.getFechaAcontecimiento());

        // se usa un payload para el dto de dinamicas, o conviene hacer otro DTO?
        List<Map<String, Object>> multimedia = (media == null ? List.<StoredMedia>of() : media)
                .stream()
                .map(m -> {
                    Map<String, Object> mm = new HashMap<>();
                    mm.put("tipo", m.getTipo());
                    mm.put("path", m.getUrl());
                    mm.put("nombre", m.getNombre());
                    return mm;
                })
                .collect(Collectors.toList());
        payload.put("multimedia", multimedia);

        // DEBUG
        try {
            String json = objectMapper.writeValueAsString(payload);
            log.info("JSON enviado a Dinámicas PUT {}/modificar: {}", url, json);
        } catch (JsonProcessingException e) {
            log.warn("No se pudo serializar el payload a JSON", e);
        }


        String endpoint = url + "/api/hechos/contribuyente/modificar/" + dto.getId();
        return webApiCallerService.put(endpoint, dto, HechoDetalladoDTO.class);
    }

    public List<SolicitudModificacionListadaDTO> pedirSolicitudesEdicion() {
        return webApiCallerService.getList(url + "/api/hechos/admin/solicitudesDeEdicion", SolicitudModificacionListadaDTO.class);
    }

    public SolicitudModificacionDTO pedirSolicitudModificacion(Long id){
        return webApiCallerService.get(url+"/api/hechos/admin/solicitudesDeEdicion/" + id, SolicitudModificacionDTO.class);
    }

    public void evaluar(Long id, EvaluacionDeSolicitudEdicionDTO evaluacionDTO) {
        webApiCallerService.put(url+"/admin/solicitudesDeEdicion/"+id,evaluacionDTO,Void.class);
    }
}