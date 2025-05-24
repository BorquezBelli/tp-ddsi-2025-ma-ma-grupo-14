package dds.ar.utn.proxy.models.conversores.impl;

import dds.ar.utn.proxy.models.conversores.IConversorDTOASolicitud;
import dds.ar.utn.proxy.models.dtos.input.SolicitudDeEliminacionInputDTO;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;
import org.springframework.stereotype.Component;

@Component
public class ConversorDTOASolicitud implements IConversorDTOASolicitud {
    @Override
    public SolicitudDeEliminacion conversorDTOASolicitud(SolicitudDeEliminacionInputDTO solicitudDeEliminacionInputDTO) {
        return SolicitudDeEliminacion.of(
                solicitudDeEliminacionInputDTO.getJustificacion(),
                solicitudDeEliminacionInputDTO.getIdHecho());
    }
}
