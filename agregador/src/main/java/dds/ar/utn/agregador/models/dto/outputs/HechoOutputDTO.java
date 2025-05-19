package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HechoOutputDTO {

    public static HechoOutputDTO of(Hecho hecho){
        return HechoOutputDTO.builder().build() ;
    }
}
