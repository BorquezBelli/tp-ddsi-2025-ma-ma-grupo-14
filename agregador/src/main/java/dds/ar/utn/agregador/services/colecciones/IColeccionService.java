package dds.ar.utn.agregador.services.colecciones;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarColeccionOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;

import java.util.List;

public interface IColeccionService {

    List<MostrarColeccionOutputDTO> findAll();
    ColeccionOutputDTO findById(String id, Long idFuenteProxy);
    MostrarColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO);
    void eliminar(String id, Long idFuenteProxy);
    List<HechoOutputDTO> navegarColeccion(String handle, String modoDeNavegacion, CriteriosInputDTO condicionesInputDTO);
    Boolean establecerCriteriosDePertenencia(String handle, CriteriosInputDTO criteriosInputDTO);//para este ver bien como se usar query params
    void agregarConsenso(String handle, String idConsenso);
    void quitarConsenso(String handle, String idConsenso);
    void agregarOrigen(String handle, String idOrigen);
    void quitarOrigen(String handle, String idOrigen);
}
