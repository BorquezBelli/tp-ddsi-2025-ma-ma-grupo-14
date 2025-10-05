package ar.utn.ba.vistas.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HechoMultimediaDTO {
    public enum Tipo { IMAGEN, VIDEO, AUDIO }
    private Tipo tipo;
    private String url;
    private String descripcion;
}
