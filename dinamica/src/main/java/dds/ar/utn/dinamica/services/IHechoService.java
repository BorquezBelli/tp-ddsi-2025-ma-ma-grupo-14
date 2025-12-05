package dds.ar.utn.dinamica.services;

import dds.ar.utn.dinamica.models.dtos.externals.output.HechoOutputExternalDTO;
import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;

import java.util.List;

public interface IHechoService {
    List<HechoOutputExternalDTO> findAllAgregador();
    HechoOutputExternalDTO findByIdAgregador(Long id);
    List<HechoOutputDTO> findAllAdmin();
    HechoOutputDTO findByIdAdmin(Long id);
    HechoOutputDTO create(HechoInputDTO hechoInputDTO);
    List<HechoOutputExternalDTO> findAllAgregadorModificados();
    //List<HechoOutputExternalDTO> updateAgregador(List<HechoOutputExternalDTO> hechosModificados);
    void softDelete(Long id);
    void delete(Long id);
    HechoOutputDTO update(Long id, HechoInputDTO hechoInputDTO); //para modificar
    Boolean estaConsensuado(HechoInputDTO hechoInputDTO);
    List<HechoOutputDTO> findAllByContribuyenteId(Long contribuyenteId);
}
