package dds.ar.utn.proxy.models.conversores;

import dds.ar.utn.proxy.models.dtos.input.SolicitudDeEliminacionInputDTO;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;

public interface IConversorDTOASolicitud {
    SolicitudDeEliminacion conversorDTOASolicitud(SolicitudDeEliminacionInputDTO solicitudDeEliminacionInputDTO);
}
