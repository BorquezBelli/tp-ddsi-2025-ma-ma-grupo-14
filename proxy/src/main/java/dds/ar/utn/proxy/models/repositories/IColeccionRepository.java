package dds.ar.utn.proxy.models.repositories;

import dds.ar.utn.proxy.models.entities.Coleccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IColeccionRepository extends JpaRepository<Coleccion, String> {

    List<Coleccion> findByEliminada(boolean eliminada);
}
