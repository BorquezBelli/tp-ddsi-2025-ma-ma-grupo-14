package dds.ar.utn.agregador.models.dto.outputs.criterioTipoOutputs;

import dds.ar.utn.agregador.models.dto.outputs.ICriterioOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.impl.CriterioUbicacion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CriterioUbicacionOutputDTO implements ICriterioOutputDTO {
    private Double latitud;
    private Double longitud;

    public ICriterioOutputDTO of(ICriterio criterio){
        if (criterio instanceof CriterioUbicacion){
            return CriterioUbicacionOutputDTO
                    .builder()
                    .latitud(((CriterioUbicacion) criterio).getUbicacion().getLatitud())
                    .longitud(((CriterioUbicacion) criterio).getUbicacion().getLongitud())
                    .build();
        }
        return null;
    }
}
