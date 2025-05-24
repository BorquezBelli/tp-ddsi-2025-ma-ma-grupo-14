package dds.ar.utn.proxy.models.conversores;

import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Hecho;

public interface IConversorHechoADTO {
    HechoOutputDTO convertirHechoADTO(Hecho hecho);
}
