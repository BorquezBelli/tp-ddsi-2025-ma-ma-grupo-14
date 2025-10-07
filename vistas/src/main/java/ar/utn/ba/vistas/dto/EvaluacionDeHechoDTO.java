package ar.utn.ba.vistas.dto;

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

