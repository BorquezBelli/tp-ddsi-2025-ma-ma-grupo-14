package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;

import java.util.List;

public interface IHechoService {

    public List<HechoOutputDTO> findAll();
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO );
}
