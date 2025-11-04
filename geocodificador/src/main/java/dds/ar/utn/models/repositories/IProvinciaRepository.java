package dds.ar.utn.models.repositories;

import dds.ar.utn.models.entities.Provincia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IProvinciaRepository extends JpaRepository<Provincia, Long> {
    Optional<Provincia> findByGeorefId(String georefId);
}
