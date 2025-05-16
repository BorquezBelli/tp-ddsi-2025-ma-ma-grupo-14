package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HechoService implements IHechoService {

    @Autowired
    private IHechoRepository hechoRepository;

    @Override
    public List<HechoOutputDTO> findAll() {
        return List.of();
    }

    @Override
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO) {

    }

    @Override
    public HechoOutputDTO findById(String id) {
        return null;
    }

    @Override
    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO) {
        return null;
    }

    @Override
    public void eliminar(String id) {

    }

}
