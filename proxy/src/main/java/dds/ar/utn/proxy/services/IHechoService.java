package dds.ar.utn.proxy.services;

import java.util.List;

import dds.ar.utn.proxy.models.dtos.input.HechoAChequearConsensoDTO;
import dds.ar.utn.proxy.models.dtos.input.HechoConsensuadoDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Hecho;

public interface IHechoService {
    List<HechoOutputDTO> buscarTodosLosHechos();
    List<HechoOutputDTO>buscarTodosLosHechosFiltrando(String nombreFuente, String categoria,String fecha_reporte_desde,String fecha_reporte_hasta,String fecha_acontecimiento_desde,String fecha_acontecimiento_hasta,String ubicacion);
    HechoOutputDTO eliminar(Long id);
    List<HechoOutputDTO> buscarTodosLosHechosDe(String tipoDeFuente);
    List<HechoOutputDTO> buscarTodosLosHechosDeLaFuente(String tipoDeFuente, String idFuente);
    boolean agregarConsenso(List<HechoConsensuadoDTO> listaHechosConsensuados);
    boolean esConsensuado(HechoAChequearConsensoDTO hechoAChequearConsensoDTO);
}
