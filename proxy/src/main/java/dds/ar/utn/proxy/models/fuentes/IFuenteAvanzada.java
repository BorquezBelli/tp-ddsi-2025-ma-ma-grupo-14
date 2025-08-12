package dds.ar.utn.proxy.models.fuentes;

import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;

import java.util.List;

public interface IFuenteAvanzada extends IFuenteBase{
    List<Coleccion> buscarTodasLasColecciones(String idFuente);
    List<Hecho> buscarHechosDeColeccion(String idFuente, String identificador);
    SolicitudDeEliminacion enviarSolicitud(SolicitudDeEliminacion solicitudEliminacionInputDTO);
    List<Hecho> buscarTodosLosHechosFiltrando(String nombreFuente, Filtro filtro);
}
