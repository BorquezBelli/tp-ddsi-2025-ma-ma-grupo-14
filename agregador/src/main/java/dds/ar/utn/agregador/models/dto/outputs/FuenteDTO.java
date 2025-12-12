package dds.ar.utn.agregador.models.dto.outputs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FuenteDTO {

    //revisado
    private Long id;
    private String url;
    private String tipoDeFuente;
}

