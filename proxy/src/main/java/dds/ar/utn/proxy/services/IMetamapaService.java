package dds.ar.utn.proxy.services;

import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Hecho;

import java.util.List;

public interface IMetamapaService {
    List<Hecho> buscarTodos();
    //List<ColeccionOutputDTO> buscarTodas();
    List<HechoOutputDTO> buscarHechosColeccion(String identificador);
    //Void crearSolicitudEliminacion(SolicitudEliminacionInputDTO solicitudEliminacionInputDTO);
}
