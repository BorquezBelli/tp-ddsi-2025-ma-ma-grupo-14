package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ColeccionListadaDTO {
    private String id;
    private Integer idFuenteProxy;
    private String titulo;
    private String descripcion;
    private int cantidadDeHechos;
}
