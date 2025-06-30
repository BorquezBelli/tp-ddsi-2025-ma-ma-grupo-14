package dds.ar.utn.agregador.models.dto.outputs.criterioTipoOutputs;

import dds.ar.utn.agregador.models.dto.outputs.ICriterioOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.impl.CriterioIntervaloFechaDeAcontecimiento;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CriterioIntervaloDeTiempoOutputDTO implements ICriterioOutputDTO {
    private String fechaBase;
    private String fechaFinal;

    public ICriterioOutputDTO of(ICriterio criterio){
        if (criterio instanceof CriterioIntervaloFechaDeAcontecimiento){
            return CriterioIntervaloDeTiempoOutputDTO
                    .builder()
                    .fechaBase(String.valueOf(((CriterioIntervaloFechaDeAcontecimiento) criterio).getFechaBase()))
                    .fechaBase(String.valueOf(((CriterioIntervaloFechaDeAcontecimiento) criterio).getFechaFinal()))
                    .build();
        }
        return null;//no se si deberia retornar null pero ya esta loco estoy saturado
    }
}
