package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.conversores.IConversorDTOASolicitud;
import dds.ar.utn.proxy.models.conversores.IConversorSolicitudADTO;
import dds.ar.utn.proxy.models.dtos.input.SolicitudDeEliminacionInputDTO;
import dds.ar.utn.proxy.models.dtos.output.SolicitudDeEliminacionOutputDTO;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;
import dds.ar.utn.proxy.models.fuentes.IGestorDeFuentes;
import dds.ar.utn.proxy.services.ISolicitudDeEliminacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SolicitudDeEliminacionService implements ISolicitudDeEliminacionService {
    private final IGestorDeFuentes gestorFuentes;
    @Autowired
    private IConversorSolicitudADTO conversorSolicitudADTO;
    @Autowired
    private IConversorDTOASolicitud conversorDTOASolicitud;

    public SolicitudDeEliminacionService(IGestorDeFuentes gestorFuentes){
        this.gestorFuentes = gestorFuentes;

    }

    @Override
    public SolicitudDeEliminacionOutputDTO enviarSolicitud(SolicitudDeEliminacionInputDTO solicitudDeEliminacionInputDTO) {
        SolicitudDeEliminacion solicitudDeEliminacion = gestorFuentes.enviarSolicitud(this.conversorDTOASolicitud.conversorDTOASolicitud(solicitudDeEliminacionInputDTO));
        return conversorSolicitudADTO.convertirSolicitudADTO(solicitudDeEliminacion);
    }


}
