package dds.ar.utn.agregador.models.dto.outputs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class PaginaColeccionesDTO {
    private List<MostrarColeccionOutputDTO> colecciones;
    private int paginaActual;
    private int totalPaginas;

    public static PaginaColeccionesDTO of(List<MostrarColeccionOutputDTO> colecciones, int paginaActual, int totalPaginas) {
        return builder()
                .colecciones(colecciones)
                .paginaActual(paginaActual)
                .totalPaginas(totalPaginas)
                .build();
    }
}
