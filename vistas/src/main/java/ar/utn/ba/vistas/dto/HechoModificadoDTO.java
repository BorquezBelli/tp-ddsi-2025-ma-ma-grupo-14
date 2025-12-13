package ar.utn.ba.vistas.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class HechoModificadoDTO {
    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private Long idContribuyente;
    private Boolean eliminado;
    private LocalDateTime fechaAcontecimiento;
    private String provincia;
    private String municipio;
    private String ciudad;
    private List<HechoMultimediaDTO> multimedia;
}
