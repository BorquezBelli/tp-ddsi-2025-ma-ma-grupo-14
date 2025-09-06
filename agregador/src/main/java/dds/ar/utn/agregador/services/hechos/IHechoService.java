package dds.ar.utn.agregador.services.hechos;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IHechoService {

    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO );
    public HechoOutputDTO buscarHechoDTOPorId(String id, Long idFuenteProxy);
    public HechoOutputDTO crearHechoManualmente(HechoInputDTO hechoInputDTO);
    public Mono<List<HechoOutputDTO>> buscarTodosLosHechosDTOActuales();//este es para el visualizador
    //buscar hechos persistidos y filtrar por eliminado
    //buscar hechos no persistidos (origen metamapa)


}
