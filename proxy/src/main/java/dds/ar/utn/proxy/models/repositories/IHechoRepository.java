package dds.ar.utn.proxy.models.repositories;

import dds.ar.utn.proxy.models.entities.Categoria;
import dds.ar.utn.proxy.models.entities.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IHechoRepository extends JpaRepository<Hecho, String> {
    List<Hecho> findAllByTituloAndDescripcionAndCategoriaAndLatitudAndLongitudAndFechaAcontecimientoAndEliminadoFalse(
            String titulo, String descripcion, Categoria categoria, Double latitud, Double longitud, String fechaAcontecimiento
    );

    List<Hecho> findAllByTituloAndEliminadoFalse(String titulo);

    List<Hecho> findByEliminado(Boolean eliminada);

    List<Hecho> findByOrigenAndEliminadoFalse(String apiExterna);

    Optional<Hecho> findByidEnFuente(String idEnOrigen); // para batch
}
