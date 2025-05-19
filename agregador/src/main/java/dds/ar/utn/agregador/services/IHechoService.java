package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IHechoService {

    public Mono<List<HechoOutputDTO>> findAll();
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO );
    public HechoOutputDTO findById(String id);
    public HechoOutputDTO crearManualmente(HechoInputDTO hechoInputDTO);
    public void eliminar(String id);
    public void save(Hecho hecho);
    public Mono<Void> actualizarRepositorio();
}
