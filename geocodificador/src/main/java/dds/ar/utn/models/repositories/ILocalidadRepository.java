package dds.ar.utn.models.repositories;

import dds.ar.utn.models.entities.Localidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ILocalidadRepository extends JpaRepository<Localidad, Long> {
    Optional<Localidad> findByGeorefId(String georefId);
}
