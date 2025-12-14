package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Set;

public interface ICategoriaRepository extends JpaRepository<Categoria, String> {

        Set<Categoria> findAllByClaveIn(Set<String> claves);

        Optional<Categoria> findByClave(String clave);
}
