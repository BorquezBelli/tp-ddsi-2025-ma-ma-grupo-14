package dds.ar.utn.dinamica.models.dtos.output;


import dds.ar.utn.dinamica.models.dtos.MultimediaDTO;

import dds.ar.utn.dinamica.models.entities.estado;
import lombok.Data;

import java.util.List;


@Data
public class SolicitudOutputDTO {
    private Long id;
    private String hechoId;

    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String provincia;
    private String municipio;
    private String ciudad;
    private String fechaAcontecimiento;
    private List<MultimediaDTO> contenidoMultimedia;

    private String estado;

    private String adminEvaluador;

    private String fechaCreacion;

    private String fechaModificacion;

    private String consideracionDeAdmin;
}
