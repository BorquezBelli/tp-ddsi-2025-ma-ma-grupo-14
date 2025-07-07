package dds.ar.utn.agregador.services.colecciones;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.ICriterioInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.ModoDeNavegacion;

import java.util.List;

public interface IColeccionService {

    List<ColeccionOutputDTO> findAll();
    ColeccionOutputDTO findByHandle(String handle);
    ColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO, CriteriosInputDTO criteriosInputDTO);
    void eliminar(String handle);
    List<HechoOutputDTO> navegarColeccion(String handle, String modoDeNavegacion, CriteriosInputDTO condicionesInputDTO);
    Boolean establecerCriteriosDePertenencia(String handle, CriteriosInputDTO criteriosInputDTO);//para este ver bien como se usar query params
    void agregarConsenso(String handle, String idConsenso);
    void quitarConsenso(String handle, String idConsenso);
    void agregarOrigen(String handle, String idOrigen);
    void quitarOrigen(String handle, String idOrigen);
}
