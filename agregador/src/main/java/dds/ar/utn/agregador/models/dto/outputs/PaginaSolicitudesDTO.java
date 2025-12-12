package dds.ar.utn.agregador.models.dto.outputs;

import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class PaginaSolicitudesDTO {
    private List<MostrarSolicitudOutputDTO> solicitudes;
    private int pagina;
    private int totalPaginas;

    //revisado

    public static PaginaSolicitudesDTO of(List<MostrarSolicitudOutputDTO> solicitudes, int paginaActual, int totalPaginas) {
        return builder()
                .solicitudes(solicitudes)
                .pagina(paginaActual)
                .totalPaginas(totalPaginas)
                .build();
    }
}
