package dds.ar.utn.agregador.models.dto.outputs.criterioTipoOutputs;

import dds.ar.utn.agregador.models.dto.outputs.ICriterioOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.impl.CriterioTitulo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CriterioTituloOutputDTO implements ICriterioOutputDTO {
    private String titulo;

    public ICriterioOutputDTO of(ICriterio criterio){
        if (criterio instanceof CriterioTitulo){
            return CriterioTituloOutputDTO
                    .builder()
                    .titulo(((CriterioTitulo) criterio).getTitulo())
                    .build();
        }
        return null;//no se si deberia retornar null pero ya esta loco estoy saturado
    }
}
