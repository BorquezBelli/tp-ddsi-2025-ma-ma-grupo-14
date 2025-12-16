package ar.utn.ba.vistas.dto;

import lombok.Data;

@Data
public class SolicitudModificacionListadaDTO {
    private Long id;
    private String hechoId;
    private String titulo;
    private String estado;
    private String adminEvaluador;
}