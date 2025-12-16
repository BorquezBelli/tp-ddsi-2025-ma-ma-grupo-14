package dds.ar.utn.dinamica.models.repositories;

import dds.ar.utn.dinamica.models.entities.SolicitudDeEdicion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISolicitudDeEdicionRepository extends JpaRepository<SolicitudDeEdicion, Long> {

    SolicitudDeEdicion findByHechoId(String id);
}
