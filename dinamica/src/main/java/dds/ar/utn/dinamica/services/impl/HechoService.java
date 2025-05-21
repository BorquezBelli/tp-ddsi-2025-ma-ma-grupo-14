package dds.ar.utn.dinamica.services.impl;

import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.services.IHechoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HechoService implements IHechoService {
    @Override
    public List<HechoOutputDTO> findAll() {

        return null;
    }

    @Override
    public HechoOutputDTO findById(Long id) {
        return null;
    }

    @Override
    public HechoOutputDTO create(HechoInputDTO hechoInputDTO) {
        return null;
    }

    @Override
    public void delete(Long id) {
    }

    @Override
    public HechoOutputDTO update(Long id, HechoInputDTO hechoInputDTO) {
        return null;
    }
}
