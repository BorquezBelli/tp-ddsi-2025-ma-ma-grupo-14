package dds.ar.utn.proxy.services;

import java.util.List;

import dds.ar.utn.proxy.models.dtos.input.HechoAChequearConsensoDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;

public interface IHechoService {
    HechoOutputDTO buscarHecho(String id);
    List<HechoOutputDTO> buscarTodosLosHechosDeMetamapa(Filtro filtro);
    List<HechoOutputDTO> buscarTodosLosActualizadosEn(String fecha);
    void eliminar(String id);
    List<HechoOutputDTO> buscarTodosLosActualizables();
    boolean esConsensuado(HechoAChequearConsensoDTO hechoAChequearConsensoDTO);
}
