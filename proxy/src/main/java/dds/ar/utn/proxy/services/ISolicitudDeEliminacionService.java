package dds.ar.utn.proxy.services;

import dds.ar.utn.proxy.models.dtos.input.SolicitudDeEliminacionInputDTO;

public interface ISolicitudDeEliminacionService {
    boolean enviarSolicitud(SolicitudDeEliminacionInputDTO solicitudDeEliminacionInputDTO);
}
