package dds.ar.utn.agregador.models.dto.outputs.criterioTipoOutputs;

import dds.ar.utn.agregador.models.dto.outputs.ICriterioOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.ICriterio;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioEtiqueta;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioIntervaloDeTiempo;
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
        if (criterio instanceof CriterioIntervaloDeTiempo){
            return CriterioIntervaloDeTiempoOutputDTO
                    .builder()
                    .fechaBase(String.valueOf(((CriterioIntervaloDeTiempo) criterio).getFechaBase()))
                    .fechaBase(String.valueOf(((CriterioIntervaloDeTiempo) criterio).getFechaFinal()))
                    .build();
        }
        return null;//no se si deberia retornar null pero ya esta loco estoy saturado
    }
}
