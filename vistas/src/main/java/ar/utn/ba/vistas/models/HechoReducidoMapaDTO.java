package ar.utn.ba.vistas.models;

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
    private double latitud;
    private double longitud;
}
