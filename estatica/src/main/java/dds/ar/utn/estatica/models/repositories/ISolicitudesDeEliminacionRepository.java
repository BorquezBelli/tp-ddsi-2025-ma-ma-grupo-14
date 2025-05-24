package dds.ar.utn.estatica.models.repositories;

import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.entities.solicitudDeEliminacion.SolicitudDeEliminacion;

import java.util.List;

public interface ISolicitudesDeEliminacionRepository {
    public SolicitudDeEliminacion findById(Long id);
    public List<SolicitudDeEliminacion> findAll();
    public void save(SolicitudDeEliminacion solicitudDeEliminacion);
    public void delete(SolicitudDeEliminacion solicitudDeEliminacion);
}
