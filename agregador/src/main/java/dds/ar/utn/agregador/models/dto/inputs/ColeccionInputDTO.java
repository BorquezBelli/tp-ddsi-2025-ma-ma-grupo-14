package dds.ar.utn.agregador.models.dto.inputs;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ColeccionInputDTO {

    private String idDeColeccion;
    private String titulo;
    private String descripcion;
    private String categoria; //para el criterio
    private String provincia; // para el criterio
    private String municipio; // para el criteiro
    private String ciudad; // para el criterio
    private String fechaAcontecimientoMinima; // para el criterio
    private String fechaAcontecimientoMaxima; // para el criterio
    private String fechaCargaMinima; // para el criterio
    private String fechaCargaMaxima; // para el criterio
    private String tipoDeOrigen; // para el criterio
    private List<Long> fuentes; //fuentes de las que se puede pedir hechos
    private List<String> consensos; //consensos a tener en cuenta al navegar
}
