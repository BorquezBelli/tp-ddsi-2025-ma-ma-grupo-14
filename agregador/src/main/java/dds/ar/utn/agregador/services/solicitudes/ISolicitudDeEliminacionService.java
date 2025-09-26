package dds.ar.utn.agregador.services.solicitudes;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarSolicitudOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;

import java.util.List;

public interface ISolicitudDeEliminacionService {

    public SolicitudOutputDTO crear(SolicitudInputDTO solicitudInputDTO);
    public Void evaluar(Long id,Boolean evaluacion,String nombreEvaluador);
    public SolicitudOutputDTO findById(Long id);
    public List<MostrarSolicitudOutputDTO> findAll();
}
