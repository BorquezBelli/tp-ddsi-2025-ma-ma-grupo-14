package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.entities.solicitudes.EstadoDeSolicitud;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import dds.ar.utn.agregador.models.repositories.ISolicitudDeEliminacionRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


public class SolicitudDeEliminacionMemoryRepository  {

    private List<SolicitudDeEliminacion> solicitudes;

    public SolicitudDeEliminacionMemoryRepository(List<SolicitudDeEliminacion> solicitudes) {
        this.solicitudes = solicitudes;
    }

        public SolicitudDeEliminacion findById(Long id) {
        return this.solicitudes.stream().filter(s -> s.getId().equals(id)).findFirst().orElse(null);
    }

        public void save(SolicitudDeEliminacion solicitudDeEliminacion) {
        solicitudDeEliminacion.setId((long) this.solicitudes.size());
        this.solicitudes.add(solicitudDeEliminacion);
    }

        public void delete(SolicitudDeEliminacion solicitudDeEliminacion) {
        this.solicitudes.remove(solicitudDeEliminacion);
    }

        public List<SolicitudDeEliminacion> findAll() {
        return solicitudes;
    }

       public List<SolicitudDeEliminacion> findByEstado(EstadoDeSolicitud estado) {
        return List.of();
    }
}
