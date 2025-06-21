package dds.ar.utn.proxy.services;

import dds.ar.utn.proxy.models.dtos.output.ColeccionOutputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;

import java.util.List;

public interface IColeccionService {
    List<ColeccionOutputDTO> buscarTodasLasColeccionesDe(Long ID_Metamapa);
    List<HechoOutputDTO> buscarTodosLosHechosDeLaColeccionDe(Long ID_Metamapa, String handle);

}
