package dds.ar.utn.estatica.models.repositories;

import dds.ar.utn.estatica.models.entities.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IHechosRepository extends JpaRepository<Hecho, String> {
}
