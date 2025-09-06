package dds.ar.utn.models.entities.Repositories;

import dds.ar.utn.models.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public class ICategoriaRepository {
    @Repository
    public static interface iCategoriaRepository extends JpaRepository<Categoria, String> {
    }
}