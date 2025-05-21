package dds.ar.utn.dinamica.services;

import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;

import java.util.List;

public interface IHechoService {
    List<HechoOutputDTO> findAll();
    HechoOutputDTO findById(Long id);
    HechoOutputDTO create(HechoInputDTO hechoInputDTO);
    void delete(Long id);
    HechoOutputDTO update(Long id, HechoInputDTO hechoInputDTO); //para modificar
}
