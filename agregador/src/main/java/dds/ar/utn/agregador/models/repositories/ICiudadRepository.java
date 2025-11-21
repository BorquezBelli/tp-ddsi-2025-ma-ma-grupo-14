package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.contenido.Ciudad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ICiudadRepository extends JpaRepository<Ciudad, String> {

    Optional<Ciudad> findByClave(String clave);
}