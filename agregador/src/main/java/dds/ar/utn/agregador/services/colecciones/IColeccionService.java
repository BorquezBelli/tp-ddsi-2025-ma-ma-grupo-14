package dds.ar.utn.agregador.services.colecciones;

import dds.ar.utn.agregador.models.dto.inputs.CrearColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarColeccionOutputDTO;

import java.util.List;

public interface IColeccionService {

    List<MostrarColeccionOutputDTO> findAll();
    ColeccionOutputDTO findById(String id, Long idFuenteProxy);
    MostrarColeccionOutputDTO crear(CrearColeccionInputDTO crearColeccionInputDTO);
    void eliminar(String id, Long idFuenteProxy);
    List<HechoOutputDTO> navegarColeccion(String id, Long idFuenteProxy , String modoDeNavegacion, CriteriosInputDTO filtros);
    void establecerCriteriosDePertenencia(String handle, CriteriosInputDTO criteriosInputDTO);//para este ver bien como se usar query params
    void agregarConsenso(String id, String idConsenso);
    void quitarConsenso(String id, String idConsenso);
    void agregarFuente(String idColeccion, Long idFuente);
    void quitarFuente(String idColeccion, Long idFuente);
}
