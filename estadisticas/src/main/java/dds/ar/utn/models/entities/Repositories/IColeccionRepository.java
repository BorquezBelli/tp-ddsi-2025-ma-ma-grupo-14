package dds.ar.utn.models.entities.Repositories;


import dds.ar.utn.models.entities.Coleccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IColeccionRepository extends JpaRepository<Coleccion, String> {
}
