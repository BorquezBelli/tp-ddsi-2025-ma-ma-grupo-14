package dds.ar.utn.agregador.models.dto.outputs.criterioTipoOutputs;

import dds.ar.utn.agregador.models.dto.outputs.ICriterioOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.impl.CriterioCategoria;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CriterioCategoriaOutputDTO implements ICriterioOutputDTO {
    private String nombreCategoria;

    public ICriterioOutputDTO of(ICriterio criterio){
        if(criterio instanceof CriterioCategoria){
            return CriterioCategoriaOutputDTO
                    .builder()
                    .nombreCategoria(((CriterioCategoria) criterio).getCategoria().getNombre())
                    .build();
        }
        return null;//no se si deberia retornar null pero ya esta loco estoy saturado
    }
}