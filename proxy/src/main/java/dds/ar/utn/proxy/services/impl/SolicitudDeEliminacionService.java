package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.conversores.IConversorDTOASolicitud;
import dds.ar.utn.proxy.models.conversores.IConversorSolicitudADTO;
import dds.ar.utn.proxy.models.dtos.input.SolicitudDeEliminacionInputDTO;
import dds.ar.utn.proxy.models.dtos.output.SolicitudDeEliminacionOutputDTO;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;
import dds.ar.utn.proxy.models.fuentes.IFuenteAvanzada;
import dds.ar.utn.proxy.models.fuentes.IFuenteCompleta;
import dds.ar.utn.proxy.services.ISolicitudDeEliminacionService;
import org.springframework.stereotype.Service;

@Service
public class SolicitudDeEliminacionService implements ISolicitudDeEliminacionService {
    private final IFuenteCompleta gestorFuentes;
    private final IConversorSolicitudADTO conversorSolicitudADTO;
    private final IConversorDTOASolicitud conversorDTOASolicitud;

    public SolicitudDeEliminacionService(IFuenteCompleta gestorFuentes,
                                         IConversorSolicitudADTO conversorSolicitudADTO,
                                         IConversorDTOASolicitud conversorDTOASolicitud){
        this.gestorFuentes = gestorFuentes;
        this.conversorSolicitudADTO = conversorSolicitudADTO;
        this.conversorDTOASolicitud = conversorDTOASolicitud;
    }

    @Override
    public SolicitudDeEliminacionOutputDTO enviarSolicitud(SolicitudDeEliminacionInputDTO solicitudDeEliminacionInputDTO) {
        SolicitudDeEliminacion solicitudDeEliminacion = gestorFuentes.enviarSolicitud(this.conversorDTOASolicitud.conversorDTOASolicitud(solicitudDeEliminacionInputDTO));
        return conversorSolicitudADTO.convertirSolicitudADTO(solicitudDeEliminacion);
    }


}
