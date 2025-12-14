package dds.ar.utn.dinamica.models.dtos.output;

import dds.ar.utn.dinamica.models.dtos.MultimediaDTO;
import dds.ar.utn.dinamica.models.entities.estado;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class HechoOutputDTO {
    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fechaReporte;
    private String fechaAcontecimiento;
    private String fechaUltimoCambio;
    private List<MultimediaDTO> contenidoMultimedia = new ArrayList<>();
    private estado estado;
    private Long idContribuyente;
    private String provincia;
    private String municipio;
    private String ciudad;
    private Boolean esModificable;
    private Boolean activo;
}