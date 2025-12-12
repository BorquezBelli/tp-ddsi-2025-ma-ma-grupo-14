package dds.ar.utn.dinamica.services;

import dds.ar.utn.dinamica.models.dtos.externals.input.ConsensoDTO;
import dds.ar.utn.dinamica.models.dtos.externals.output.HechoOutputExternalDTO;
import dds.ar.utn.dinamica.models.dtos.input.EvaluacionDeSolicitudDTO;
import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.models.dtos.output.SolicitudListadaOutputDTO;
import dds.ar.utn.dinamica.models.dtos.output.SolicitudOutputDTO;

import java.util.List;

public interface IHechoService {
    List<HechoOutputExternalDTO> findAllAgregador();
    HechoOutputDTO findHechoByIdForContribuyente(String id);
    List<HechoOutputDTO> findAllAdmin();
    HechoOutputDTO findByIdAdmin(String id);
    HechoOutputDTO create(HechoInputDTO hechoInputDTO);
    List<HechoOutputExternalDTO> findAllAgregadorModificados();
    //List<HechoOutputExternalDTO> updateAgregador(List<HechoOutputExternalDTO> hechosModificados);
    void softDelete(String id);
    void delete(String id);
    void update(Long id, EvaluacionDeSolicitudDTO evaluacionDeSolicitudDTO); //para modificar
    Void solicitarEdicion(String id, HechoInputDTO hechoInputDTO);
    List<SolicitudListadaOutputDTO> findAllSolicitudesEdicion();
    Boolean estaConsensuado(ConsensoDTO consensoDTO);
    List<HechoOutputDTO> findAllByContribuyenteId(Long contribuyenteId);
    SolicitudOutputDTO findSolicitud(Long id);
}
