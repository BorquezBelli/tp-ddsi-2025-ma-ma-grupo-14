package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IHechoService {

    public List<HechoOutputDTO> findAll();
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO );
    public HechoOutputDTO findById(String id);
    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO);
    public void eliminar(String id);
    public Mono<Void> actualizarRepositorio();
}
