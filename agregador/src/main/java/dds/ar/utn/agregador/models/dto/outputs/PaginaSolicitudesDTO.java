package dds.ar.utn.agregador.models.dto.outputs;

import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class PaginaSolicitudesDTO {
    private List<MostrarSolicitudOutputDTO> solicitudes;
    private int paginaActual;
    private int totalPaginas;

    public static PaginaSolicitudesDTO of(List<MostrarSolicitudOutputDTO> solicitudes, int paginaActual, int totalPaginas) {
        return builder()
                .solicitudes(solicitudes)
                .paginaActual(paginaActual)
                .totalPaginas(totalPaginas)
                .build();
    }
}
