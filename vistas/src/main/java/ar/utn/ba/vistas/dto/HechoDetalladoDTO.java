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
//    private String id;
//    private String titulo;
//    private String descripcion;
//    private String categoria;
//    private Double latitud;
//    private Double longitud;
//    private String provincia;
//    private String municipio;
//    private String localidad;
//    private String fechaAcontecimiento;
//    private String fechaReporte;
//    private String fuente;
//    private String autorVisible;  // “Anónimo” o nombre
//    private List<HechoMultimediaDTO> multimedia;
//private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private List<HechoMultimediaDTO> contenidoMultimedia;
    private Long idContribuyente; //si es null, es anonimo
    private Boolean eliminado;
    private LocalDateTime fechaAcontecimiento;
}
