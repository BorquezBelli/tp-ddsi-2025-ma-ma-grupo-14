package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HechoReducidoDTO {
    private String id;
    private String titulo;
    private String descripcion;
    private Double latitud;
    private Double longitud;

    public static HechoReducidoDTO of(Hecho hecho){
        return builder().id(hecho.getId()).titulo(hecho.getTitulo()).descripcion(hecho.getDescripcion()).latitud(hecho.getCoordenada().getLatitud()).longitud(hecho.getCoordenada().getLongitud()).build();
    }
}
