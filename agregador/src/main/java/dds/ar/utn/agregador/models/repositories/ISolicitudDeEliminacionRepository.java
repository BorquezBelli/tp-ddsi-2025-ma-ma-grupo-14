package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.solicitudes.EstadoDeSolicitud;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ISolicitudDeEliminacionRepository extends JpaRepository<SolicitudDeEliminacion, Long> {

    SolicitudDeEliminacion findSolicitudDeEliminacionById(Long id);
}
