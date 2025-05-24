package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.dtos.input.SolicitudDeEliminacionInputDTO;
import dds.ar.utn.proxy.models.dtos.output.SolicitudDeEliminacionOutputDTO;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;
import dds.ar.utn.proxy.services.IMetamapaService;
import dds.ar.utn.proxy.services.ISolicitudDeEliminacionService;
import org.springframework.stereotype.Service;

@Service
public class SolicitudDeEliminacionService implements ISolicitudDeEliminacionService {
    private final IMetamapaService metamapaService;

    public SolicitudDeEliminacionService(IMetamapaService metamapaService){
        this.metamapaService = metamapaService;
    }

    @Override
    public SolicitudDeEliminacionOutputDTO enviarSolicitud(SolicitudDeEliminacionInputDTO solicitudDeEliminacionInputDTO) {
        SolicitudDeEliminacion solicitudDeEliminacion = this.metamapaService.enviarSolicitud(this.conversosrDTOASolicitud(solicitudDeEliminacionInputDTO));
        return conversorSolicituADTO(solicitudDeEliminacion);
    }

    private SolicitudDeEliminacionOutputDTO conversorSolicituADTO(SolicitudDeEliminacion solicitudDeEliminacion){
        SolicitudDeEliminacionOutputDTO solicitudDeEliminacionOutputDTO = new SolicitudDeEliminacionOutputDTO();
        solicitudDeEliminacionOutputDTO.setJustificacion(solicitudDeEliminacion.getJustificacion());
        solicitudDeEliminacionOutputDTO.setIdHecho(solicitudDeEliminacion.getIdHecho());
        return solicitudDeEliminacionOutputDTO;
    }

    private SolicitudDeEliminacion conversosrDTOASolicitud(SolicitudDeEliminacionInputDTO solicitudDeEliminacionInputDTO){
        return SolicitudDeEliminacion.of(
                solicitudDeEliminacionInputDTO.getJustificacion(),
                solicitudDeEliminacionInputDTO.getIdHecho());
    }

}
