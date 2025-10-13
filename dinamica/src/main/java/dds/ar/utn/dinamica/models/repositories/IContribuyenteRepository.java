package dds.ar.utn.dinamica.models.repositories;

import dds.ar.utn.dinamica.models.entities.Contribuyente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IContribuyenteRepository extends JpaRepository<Contribuyente, Long> {
    Contribuyente findByNombre(String nombre);
}
