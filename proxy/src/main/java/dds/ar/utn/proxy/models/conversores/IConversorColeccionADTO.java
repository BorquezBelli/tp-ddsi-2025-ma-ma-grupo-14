package dds.ar.utn.proxy.models.conversores;

import dds.ar.utn.proxy.models.dtos.output.ColeccionOutputDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;

public interface IConversorColeccionADTO {
    ColeccionOutputDTO convertirColeccionADTO(Coleccion coleccion);
}
