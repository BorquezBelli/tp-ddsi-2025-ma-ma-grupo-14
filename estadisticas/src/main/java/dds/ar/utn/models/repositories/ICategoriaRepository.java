package dds.ar.utn.models.repositories;

import dds.ar.utn.models.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

public interface ICategoriaRepository extends JpaRepository <Categoria, String> {

}
