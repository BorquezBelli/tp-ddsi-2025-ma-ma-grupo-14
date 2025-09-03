package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.contenido.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMunicipioRepository extends JpaRepository<Municipio, String> {

}
