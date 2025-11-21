package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.contenido.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IMunicipioRepository extends JpaRepository<Municipio, String> {

    Optional<Municipio> findByClave(String clave);
}