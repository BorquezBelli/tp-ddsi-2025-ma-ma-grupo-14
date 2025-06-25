package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;

import java.util.List;

public interface ISolicitudDeEliminacionService {

    public SolicitudOutputDTO crear(SolicitudInputDTO solicitudInputDTO);
    public void evaluar(Long id,boolean evaluacion,String nombreEvaluador);
    public SolicitudOutputDTO findById(Long id);
    public List<SolicitudOutputDTO> findAll();
}
