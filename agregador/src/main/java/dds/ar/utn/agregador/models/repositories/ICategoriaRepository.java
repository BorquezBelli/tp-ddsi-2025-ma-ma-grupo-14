package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;

public interface ICategoriaRepository extends JpaRepository<Categoria, String> {

        Optional<Categoria> findByClave(String clave);
}
