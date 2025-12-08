package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HechoMultimediaDTO {
    private TipoContenidoMultimedia tipo;
    private String url;
    private String descripcion;
}
