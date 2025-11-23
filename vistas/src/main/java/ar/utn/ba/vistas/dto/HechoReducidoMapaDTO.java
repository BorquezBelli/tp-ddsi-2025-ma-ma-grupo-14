package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HechoReducidoMapaDTO {

    private String id;
    private String titulo;
    private String descripcion;
    private Double latitud;
    private Double longitud;
}
