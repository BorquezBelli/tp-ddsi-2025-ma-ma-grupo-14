package ar.utn.ba.vistas.dto;

import ar.utn.ba.vistas.dto.auth.TipoContenidoMultimedia;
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
