package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HechoListadoDTO {
    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private String provincia;
    private String municipio;
    private String ciudad;
    private String fecha_acontecimiento;
    private String fecha_carga;
    private String origen;
    private String idFuenteProxy;
}

