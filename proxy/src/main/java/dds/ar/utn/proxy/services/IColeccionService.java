package dds.ar.utn.proxy.services;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionMetamapaDTO;
import dds.ar.utn.proxy.models.dtos.output.ColeccionOutputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Filtro;

import java.util.List;

public interface IColeccionService {
    List<ColeccionOutputDTO> buscarTodasLasColecciones();
    List<ColeccionMetamapaDTO> buscarTodasLasColeccionesActualizadas(String fechaActualizacion);
    void eliminarColeccion(String id);
    List<HechoOutputDTO> navegarColeccion(String id, String modoDeNavegacion, Filtro filtro);

}
