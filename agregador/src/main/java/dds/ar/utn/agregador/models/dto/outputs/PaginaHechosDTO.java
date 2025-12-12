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
public class PaginaHechosDTO {

    //revisado

    private List<HechoListadoDTO> hechos;
    private int pagina;
    private int totalPaginas;

    public static PaginaHechosDTO of(List<HechoListadoDTO> hechos, int paginaActual, int totalPaginas) {
        return builder()
                .hechos(hechos)
                .pagina(paginaActual)
                .totalPaginas(totalPaginas)
                .build();
    }
}
