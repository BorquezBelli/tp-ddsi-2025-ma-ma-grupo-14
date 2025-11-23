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
public class PaginaDeSolicitudesDTO {
    private List<SolicitudListadaDTO> solicitudes;
    private Integer pagina;
    private Integer totalPaginas;
}