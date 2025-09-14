package dds.ar.utn.agregador.services.hechos;

import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;


import java.util.List;
import java.util.Set;

public interface IHechoService {

    void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO );
    HechoOutputDTO buscarHechoDTOPorId(String id, Long idFuenteProxy);
    Set<HechoOutputDTO> buscarTodosLosHechosActuales();//este es para el visualizador
    List<HechoEstadisticasDTO> informarHechos(String fechaLimiteActualizacion);


}
