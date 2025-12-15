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
    //TODO: Rompe por "temporals format" Cambiar LAS FECHAS de string a LocalDateTime? Tambien hacerlo en el dto del back de dinamicas...
    private String fechaAcontecimiento;
    private String fechaReporte; //fecha de creacion
    private List<HechoMultimediaDTO> contenidoMultimedia;
    private String idFuenteProxy;
    private String origen;
    private String autorVisible;
    private Long idContribuyente; // puede ser null
    private Boolean esModificable;
    private Boolean activo;
}
