package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IColeccionRepository extends JpaRepository<Coleccion,String> {

    Coleccion findColeccionById(String id);
}
