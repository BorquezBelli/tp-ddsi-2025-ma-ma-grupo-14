package dds.ar.utn.agregador.models.dto.externals.outputs;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ColeccionEstadisticasDTO {

    String id;
    String titulo;
    List<HechoEstadisticasDTO> hechos;
    Boolean eliminada;

    public static ColeccionEstadisticasDTO of(Coleccion coleccion){
        return builder()
                .id(coleccion.getId())
                .titulo(coleccion.getTitulo())
                .eliminada(coleccion.getEliminada())
                .build();
    }
}
