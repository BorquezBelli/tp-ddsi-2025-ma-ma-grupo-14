package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.Set;

public interface IHechoRepository extends JpaRepository<Hecho, String> {

    Set<Hecho> findByEliminado(Boolean eliminada);

    Hecho findHechoById(String id);

    Set<Hecho> findHechoByUltimaFechaActualizacionAfter(LocalDateTime param);

    @Query(
            value = "SELECT * FROM hechos WHERE eliminado = false ORDER BY RAND() LIMIT 6",
            nativeQuery = true
    )
    Set<Hecho> find6RandomActivos();

}
