package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public interface ISolicitudDeEliminacionRepository extends JpaRepository<SolicitudDeEliminacion, Long> {

    SolicitudDeEliminacion findSolicitudDeEliminacionById(Long id);

    List<SolicitudDeEliminacion> findByFechaYHoraDeCreacionAfter(LocalDateTime fecha);
}
