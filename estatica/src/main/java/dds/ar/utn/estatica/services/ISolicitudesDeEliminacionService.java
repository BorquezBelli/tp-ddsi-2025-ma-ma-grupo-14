package dds.ar.utn.estatica.services;

import dds.ar.utn.estatica.models.dtos.output.SolicitudDeEliminacionOutputDTO;

import java.util.List;

public interface ISolicitudesDeEliminacionService {
    List<SolicitudDeEliminacionOutputDTO> buscarTodas();
}
