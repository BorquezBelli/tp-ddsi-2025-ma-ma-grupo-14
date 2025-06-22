package dds.ar.utn.agregador.models.dto.inputs;

import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.ModoDeNavegacion;
import lombok.Data;

@Data
public class NavegarColeccionInputDTO {
    ModoDeNavegacion modoDeNavegacion;
    ICriterioInputDTO[] criterios;
}
