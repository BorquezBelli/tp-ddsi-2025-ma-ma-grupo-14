package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ColeccionOutputDTO {

    private String titulo;
    private String descripcion;
    private String id;
    // todo private List<ICriterioOutputDTO> criteriosDePertenencia;
    private List<HechoOutputDTO> hechos;

    public static ColeccionOutputDTO of(Coleccion coleccion) {
        return builder()
                .titulo(coleccion.getTitulo())
                .descripcion(coleccion.getDescripcion())
                .id(coleccion.getId())
                // todo .criteriosDePertenencia(coleccion.getCriteriosDePertenencia().stream().map(ICriterioOutputDTO::of).collect(Collectors.toList()))
                .build();
    }


}
