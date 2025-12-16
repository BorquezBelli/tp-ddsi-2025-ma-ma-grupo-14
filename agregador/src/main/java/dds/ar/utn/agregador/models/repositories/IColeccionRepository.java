package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;


public interface IColeccionRepository extends JpaRepository<Coleccion,String> {

    Coleccion findColeccionById(String id);

    List<Coleccion> findByEliminada(Boolean eliminada);

    List<Coleccion> findByUltimaFechaCambioDeContenidoAfter(LocalDateTime fecha);



    @Query(
            value = "SELECT * FROM colecciones WHERE eliminada = false ORDER BY RAND() LIMIT 6",
            nativeQuery = true
    )
    List<Coleccion> find6RandomActivas();

}
