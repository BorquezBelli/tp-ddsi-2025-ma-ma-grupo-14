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

    //revisado

    private List<MostrarColeccionOutputDTO> colecciones;
    private int pagina;
    private int totalPaginas;

    public static PaginaColeccionesDTO of(List<MostrarColeccionOutputDTO> colecciones, int paginaActual, int totalPaginas) {
        return builder()
                .colecciones(colecciones)
                .pagina(paginaActual)
                .totalPaginas(totalPaginas)
                .build();
    }
}
