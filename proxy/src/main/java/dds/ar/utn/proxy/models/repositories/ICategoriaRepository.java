package dds.ar.utn.proxy.models.repositories;

import dds.ar.utn.proxy.models.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICategoriaRepository extends JpaRepository<Categoria, String> {
}
