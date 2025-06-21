package dds.ar.utn.agregador.models.dto.outputs.criterioTipoOutputs;

import dds.ar.utn.agregador.models.dto.outputs.ICriterioOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.ICriterio;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioCategoria;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioDescripcion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CriterioDescripcionOutputDTO implements ICriterioOutputDTO {
    private String descripcion;

    public ICriterioOutputDTO of(ICriterio criterio){
        if(criterio instanceof CriterioDescripcion){
            return CriterioDescripcionOutputDTO
                    .builder()
                    .descripcion(((CriterioDescripcion) criterio).getDescripcion())
                    .build();
        }
        return null;//no se si deberia retornar null pero ya esta loco estoy saturado
    }
}
