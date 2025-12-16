package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.contenido.Ciudad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Set;

public interface ICiudadRepository extends JpaRepository<Ciudad, String> {

    Set<Ciudad> findAllByClaveIn(Set<String> claves);

    Optional<Ciudad> findByClave(String clave);
}