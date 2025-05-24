package dds.ar.utn.proxy.models.conversores.impl;

import dds.ar.utn.proxy.models.conversores.IConversorSolicitudADTO;
import dds.ar.utn.proxy.models.dtos.output.SolicitudDeEliminacionOutputDTO;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;
import org.springframework.stereotype.Component;

@Component
public class ConversorSolicitudADTO implements IConversorSolicitudADTO {
    @Override
    public SolicitudDeEliminacionOutputDTO convertirSolicitudADTO(SolicitudDeEliminacion solicitudDeEliminacion) {
        SolicitudDeEliminacionOutputDTO solicitudDeEliminacionOutputDTO = new SolicitudDeEliminacionOutputDTO();
        solicitudDeEliminacionOutputDTO.setIdHecho(solicitudDeEliminacion.getIdHecho());
        solicitudDeEliminacionOutputDTO.setJustificacion(solicitudDeEliminacion.getJustificacion());
        return solicitudDeEliminacionOutputDTO;
    }
}
