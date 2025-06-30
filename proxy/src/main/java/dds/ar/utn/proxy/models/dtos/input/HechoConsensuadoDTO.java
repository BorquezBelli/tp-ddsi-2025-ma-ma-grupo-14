package dds.ar.utn.proxy.models.dtos.input;

import lombok.Data;

import java.util.List;

@Data
public class HechoConsensuadoDTO {
    private Long idHecho;
    private List<String> consensos;
}
