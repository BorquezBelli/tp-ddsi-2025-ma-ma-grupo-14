package dds.ar.utn.agregador.models.dto.outputs.criterioTipoOutputs;

import dds.ar.utn.agregador.models.dto.outputs.ICriterioOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.impl.CriterioTipoDeOrigen;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CriterioOrigenOutputDTO {
    private String nombreOrigen;
    private String idOrigen;

    public ICriterioOutputDTO of(Criterio criterio){
        if (criterio instanceof CriterioTipoDeOrigen){
            return (ICriterioOutputDTO) CriterioOrigenOutputDTO//no se porque aca me hace castearlo y antes no
                    .builder()
                    .nombreOrigen(((CriterioTipoDeOrigen) criterio).getOrigen().getNombre())
                    .idOrigen(((CriterioTipoDeOrigen) criterio).getOrigen().getId())
                    .build();
        }
        return null;//no se si deberia retornar null pero ya esta loco estoy saturado
    }
}
