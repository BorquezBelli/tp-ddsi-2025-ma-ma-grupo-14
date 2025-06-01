package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.solicitudes.EstadoDeSolicitud;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;

import java.util.List;

public interface ISolicitudDeEliminacionRepository {

    public SolicitudDeEliminacion findById(Long id);
    public void save (SolicitudDeEliminacion coleccion);
    public void delete(SolicitudDeEliminacion coleccion);
    public List<SolicitudDeEliminacion> findAll();
    public List<SolicitudDeEliminacion> findByEstado(EstadoDeSolicitud estado);
}
