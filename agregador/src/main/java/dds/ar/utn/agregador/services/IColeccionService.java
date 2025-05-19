package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriterioDePertenenciaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.ICondicionInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;

import java.util.List;

public interface IColeccionService {

    public List<ColeccionOutputDTO> findAll();
    public ColeccionOutputDTO findByHandle(String handle);
    public ColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO, CriterioDePertenenciaInputDTO criterioDePertenenciaInputDTO);
    public void eliminar(String handle);
    public List<HechoOutputDTO> navegarColeccion(String handle, ICondicionInputDTO... condicionesInputDTO);
    public boolean establecerCriterioDePertenencia(String handle, ICondicionInputDTO... condicionesInputDTO );//para este ver bien como se usar query params
    public void actualizarColecciones();
}
