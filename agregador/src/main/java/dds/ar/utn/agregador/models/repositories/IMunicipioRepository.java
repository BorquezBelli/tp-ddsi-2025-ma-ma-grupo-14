package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.contenido.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Set;

public interface IMunicipioRepository extends JpaRepository<Municipio, String> {

    Set<Municipio> findAllByClaveIn(Set<String> claves);

    Optional<Municipio> findByClave(String clave);
}