package dds.ar.utn.models.entities.Repositories;

import dds.ar.utn.models.entities.Provincia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProvinciaRepository extends JpaRepository<Provincia, String> {
}
