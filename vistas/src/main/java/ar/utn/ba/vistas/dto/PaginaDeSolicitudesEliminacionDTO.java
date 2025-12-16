package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginaDeSolicitudesEliminacionDTO {
    private List<SolicitudEliminacionListadaDTO> solicitudes;
    private Integer pagina;
    private Integer totalPaginas;
}