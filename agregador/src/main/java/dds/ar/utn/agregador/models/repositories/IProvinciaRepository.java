package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.contenido.Provincia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Set;

public interface IProvinciaRepository  extends JpaRepository<Provincia, String> {

    Set<Provincia> findAllByClaveIn(Set<String> claves);

    Optional<Provincia> findByClave(String clave);
}