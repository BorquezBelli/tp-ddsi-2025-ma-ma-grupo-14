package dds.ar.utn.proxy.services;

import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Hecho;

import java.util.List;

public interface IMetamapaService {
    List<Hecho> buscarTodos();
    List<Coleccion> buscarTodas(String nombreMetamapa);
    List<HechoOutputDTO> buscarHechosColeccion(String nombreMetamapa, String identificador);
    //Void crearSolicitudEliminacion(SolicitudEliminacionInputDTO solicitudEliminacionInputDTO);
}
