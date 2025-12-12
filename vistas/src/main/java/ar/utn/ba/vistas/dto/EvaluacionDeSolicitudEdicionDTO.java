package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class EvaluacionDeSolicitudEdicionDTO {
    String admin;
    Boolean evaluacion;
    String consideraciones;
}
