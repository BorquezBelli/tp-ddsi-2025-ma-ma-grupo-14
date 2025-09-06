package dds.ar.utn.agregador.services.hechos;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;


import java.util.Set;

public interface IHechoService {

    void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO );
    HechoOutputDTO buscarHechoDTOPorId(String id, Long idFuenteProxy);
    Set<HechoOutputDTO> buscarTodosLosHechosDTOActuales();//este es para el visualizador



}
