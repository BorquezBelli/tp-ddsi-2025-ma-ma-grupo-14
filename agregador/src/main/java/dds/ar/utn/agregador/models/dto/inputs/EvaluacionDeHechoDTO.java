package dds.ar.utn.agregador.models.dto.inputs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EvaluacionDeHechoDTO {
    private String nombreEvaluador;
    private Boolean evaluacion;
}
