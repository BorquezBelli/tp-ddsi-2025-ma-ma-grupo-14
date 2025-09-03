package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IFuenteRepository extends JpaRepository<Fuente, Long> {


}
