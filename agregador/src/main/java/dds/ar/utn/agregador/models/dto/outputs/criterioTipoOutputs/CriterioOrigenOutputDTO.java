package dds.ar.utn.agregador.models.dto.outputs.criterioTipoOutputs;

import dds.ar.utn.agregador.models.dto.inputs.ICriterioInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ICriterioOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.ICriterio;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioEtiqueta;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioIntervaloDeTiempo;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioOrigen;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CriterioOrigenOutputDTO implements ICriterioInputDTO {
    private String nombreOrigen;
    private String idOrigen;

    public ICriterioOutputDTO of(ICriterio criterio){
        if (criterio instanceof CriterioOrigen){
            return (ICriterioOutputDTO) CriterioOrigenOutputDTO//no se porque aca me hace castearlo y antes no
                    .builder()
                    .nombreOrigen(((CriterioOrigen) criterio).getOrigen().getNombre())
                    .idOrigen(((CriterioOrigen) criterio).getOrigen().getId())
                    .build();
        }
        return null;//no se si deberia retornar null pero ya esta loco estoy saturado
    }
}
