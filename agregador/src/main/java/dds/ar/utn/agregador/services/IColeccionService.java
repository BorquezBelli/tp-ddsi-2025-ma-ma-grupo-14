package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriterioDePertenenciaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.ICriterioInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.ModoDeNavegacion;

import java.util.List;

public interface IColeccionService {

    public List<ColeccionOutputDTO> findAll();
    public ColeccionOutputDTO findByHandle(String handle);
    public ColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO, ICriterioInputDTO...criteriosInputDTO)
    public void eliminar(String handle);
    public List<HechoOutputDTO> navegarColeccion(String handle, ModoDeNavegacion modoDeNavegacion, ICriterioInputDTO... condicionesInputDTO);
    public boolean establecerCriteriosDePertenencia(String handle, ICriterioInputDTO... criteriosInputDTO)//para este ver bien como se usar query params

}
