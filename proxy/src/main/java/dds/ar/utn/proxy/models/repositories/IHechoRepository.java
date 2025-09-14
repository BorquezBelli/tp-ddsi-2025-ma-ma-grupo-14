package dds.ar.utn.proxy.models.repositories;

import dds.ar.utn.proxy.models.entities.Categoria;
import dds.ar.utn.proxy.models.entities.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Set;

public interface IHechoRepository extends JpaRepository<Hecho, String> {
    List<Hecho> findAllByTituloAndDescripcionAndCategoriaAndLatitudAndLongitudAndFechaAcontecimiento(
            String titulo, String descripcion, Categoria categoria, Double latitud, Double longitud, String fechaAcontecimiento
    );

    List<Hecho> findAllByTitulo(String titulo);

    List<Hecho> findByEliminado(Boolean eliminada);

}
