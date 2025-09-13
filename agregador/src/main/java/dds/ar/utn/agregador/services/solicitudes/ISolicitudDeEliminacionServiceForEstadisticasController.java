package dds.ar.utn.agregador.services.solicitudes;

import dds.ar.utn.agregador.models.dto.externals.outputs.SolicitudEstadisticasDTO;

import java.util.List;

public interface ISolicitudDeEliminacionServiceForEstadisticasController {

    List<SolicitudEstadisticasDTO> informarSolicitudesDeEliminacion(String fechaLimiteActualizacion);
}
