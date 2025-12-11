package dds.ar.utn.dinamica.models.repositories;

import dds.ar.utn.dinamica.models.entities.EdicionDeHecho;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEdicionDeHechoRepository extends JpaRepository<EdicionDeHecho, Long> {
}
