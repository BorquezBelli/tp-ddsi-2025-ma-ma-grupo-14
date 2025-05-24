package dds.ar.utn.proxy.models.conversores;

import dds.ar.utn.proxy.models.dtos.output.SolicitudDeEliminacionOutputDTO;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;

public interface IConversorSolicitudADTO {
    SolicitudDeEliminacionOutputDTO convertirSolicitudADTO(SolicitudDeEliminacion solicitudDeEliminacion);
}
