package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CondicionInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;

import java.util.List;

public interface IColeccionService {

    public List<ColeccionOutputDTO> findAll();
    public ColeccionOutputDTO findById(Long id);
    public ColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO);
    public void eliminar(Long id);
    public List<HechoOutputDTO> navegarColeccion(Long id, CondicionInputDTO... condicionesInputDTO);
    public void establecerCriterioDePertenencia(Long id, CondicionInputDTO... condicionesInputDTO );//para este ver bien como se usar query params
}
