package dds.ar.utn.agregador.models.dto.outputs.criterioTipoOutputs;

import dds.ar.utn.agregador.models.dto.outputs.ICriterioOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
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

    public ICriterioOutputDTO of(Criterio criterio){
        if (criterio instanceof CriterioUbicacion){
            return CriterioUbicacionOutputDTO
                    .builder()
                    .latitud(((CriterioUbicacion) criterio).getCoordenada().getLatitud())
                    .longitud(((CriterioUbicacion) criterio).getCoordenada().getLongitud())
                    .build();
        }
        return null;
    }
}
