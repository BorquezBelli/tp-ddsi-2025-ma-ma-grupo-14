package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HechoDetalladoDTO {
    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String provincia;
    private String municipio;
    private String ciudad;
    private LocalDateTime fechaAcontecimiento;
    private String fechaReporte; //fecha de creacion
    private List<HechoMultimediaDTO> contenidoMultimedia;
    private String idFuenteProxy;
    private String origen;
    private String autorVisible;  // “Anónimo” o nombre
    private Long idContribuyente; // puede ser null
    private Boolean esModificable;
    private Boolean activo;
}
