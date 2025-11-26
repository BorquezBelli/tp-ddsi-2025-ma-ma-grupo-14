package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
    private String fechaAcontecimiento;
    private String fechaReporte;
    private String fuente;
    private String idFuenteProxy;
    private String autorVisible;  // “Anónimo” o nombre
    private Long idContribuyente; // puede ser null
    private List<HechoMultimediaDTO> multimedia;
    private String provincia;
    private String municipio;
    private String ciudad;
}
