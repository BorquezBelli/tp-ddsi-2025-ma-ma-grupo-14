package dds.ar.utn.agregador.models.dto.outputs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListaFuentesDTO {

    //revisado
    List<FuenteDTO> fuentes;
}
