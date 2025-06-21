package dds.ar.utn.agregador.models.dto.outputs.criterioTipoOutputs;

import dds.ar.utn.agregador.models.dto.outputs.ICriterioOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.ICriterio;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioDescripcion;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioEtiqueta;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CriterioEtiquetaOutputDTO implements ICriterioOutputDTO {
    private String nombreEtiqueta;
    private String descripcionEtiqueta;

    public ICriterioOutputDTO of(ICriterio criterio){
        if (criterio instanceof CriterioEtiqueta){
            return CriterioEtiquetaOutputDTO
                    .builder()
                    .nombreEtiqueta(((CriterioEtiqueta) criterio).getEtiqueta().getNombre())
                    .descripcionEtiqueta(((CriterioEtiqueta) criterio).getEtiqueta().getDescripcion())
                    .build();
        }
        return null;//no se si deberia retornar null pero ya esta loco estoy saturado
    }
}
