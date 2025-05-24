package dds.ar.utn.estatica.models.repositories.impl;

import dds.ar.utn.estatica.models.entities.solicitudDeEliminacion.SolicitudDeEliminacion;
import dds.ar.utn.estatica.models.repositories.ISolicitudesDeEliminacionRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class SolicitudesDeEliminacionRepository implements ISolicitudesDeEliminacionRepository {
    private List<SolicitudDeEliminacion> solicitudesDeEliminacion;

    public SolicitudesDeEliminacionRepository() {
        this.solicitudesDeEliminacion = new ArrayList<>();
    }
    @Override
    public List<SolicitudDeEliminacion> findAll() {
        return this.solicitudesDeEliminacion;
    }

    @Override
    public SolicitudDeEliminacion findById(Long id) {
        return this.solicitudesDeEliminacion
                .stream()
                .filter(solicitud -> solicitud.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void save(SolicitudDeEliminacion solicitudDeEliminacion) {
        this.solicitudesDeEliminacion.add(solicitudDeEliminacion);
    }

    @Override
    public void delete(SolicitudDeEliminacion solicitudDeEliminacion) {
        this.solicitudesDeEliminacion.remove(solicitudDeEliminacion);
    }

}
