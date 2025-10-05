package dds.ar.utn.proxy.models.fuentes;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionMetamapaDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;

import java.util.List;

public interface IFuenteAvanzada extends IFuenteBase{
    List<ColeccionMetamapaDTO> buscarTodasLasColecciones();
    List<ColeccionMetamapaDTO> buscarColeccionesActualizadasEn(String fechaActualizacion);
    List<HechoOutputDTO> navegarColeccion(String idMetamapa, String modoDeNavegacion, Filtro filtro);
    SolicitudDeEliminacion enviarSolicitud(SolicitudDeEliminacion solicitudEliminacionInputDTO);
    List<HechoServiciosExternosDTO> buscarTodosLosHechosActualizadosEn(String fechaActualizacion);
    List<HechoOutputDTO> buscarTodosLosHechosFiltrando(Filtro filtro);
}
