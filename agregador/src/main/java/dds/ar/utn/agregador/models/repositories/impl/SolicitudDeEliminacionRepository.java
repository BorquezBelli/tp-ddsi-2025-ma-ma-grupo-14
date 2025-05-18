package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.solicitudes.EstadoDeSolicitud;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import dds.ar.utn.agregador.models.repositories.ISolicitudDeEliminacionRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SolicitudDeEliminacionRepository implements ISolicitudDeEliminacionRepository {

    private List<SolicitudDeEliminacion> solicitudes;

    public SolicitudDeEliminacionRepository(List<SolicitudDeEliminacion> solicitudes) {
        this.solicitudes = solicitudes;
    }

    @Override
    public SolicitudDeEliminacion findById(Long id) {
        return this.solicitudes.stream().filter(s -> s.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public void save(SolicitudDeEliminacion solicitudDeEliminacion) {
        solicitudDeEliminacion.setId((long) this.solicitudes.size());
        this.solicitudes.add(solicitudDeEliminacion);
    }

    @Override
    public void delete(SolicitudDeEliminacion solicitudDeEliminacion) {
        this.solicitudes.remove(solicitudDeEliminacion);
    }

    @Override
    public List<SolicitudDeEliminacion> findAll() {
        return solicitudes;
    }

    @Override
    public List<SolicitudDeEliminacion> findByEstado(EstadoDeSolicitud estado) {
        return solicitudes;
    }
}
