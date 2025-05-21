package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;

public interface ISolicitudDeEliminacionService {

    public SolicitudOutputDTO crear(SolicitudInputDTO solicitudInputDTO);
    public void evaluar(Long id,boolean evaluacion,String nombreEvaluador);
    public SolicitudOutputDTO findById(Long id);
}
