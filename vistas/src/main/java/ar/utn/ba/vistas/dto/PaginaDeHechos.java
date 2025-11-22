package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginaDeHechos {
    private List<HechoListadoDTO> hechos = new ArrayList<>();
    private Integer pagina;
    private Integer totalDePaginas;
}
