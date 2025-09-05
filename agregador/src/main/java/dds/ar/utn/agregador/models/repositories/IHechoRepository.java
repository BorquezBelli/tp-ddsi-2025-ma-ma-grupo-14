package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Set;

public interface IHechoRepository extends JpaRepository<Hecho, String> {

    Set<Hecho> findByEliminado(Boolean eliminada);

    Hecho findHechoById(String id);
}
