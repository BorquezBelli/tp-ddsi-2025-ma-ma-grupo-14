package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface IColeccionRepository extends JpaRepository<Coleccion,String> {

    Coleccion findColeccionById(String id);

    List<Coleccion> findByEliminada(Boolean eliminada);

}
