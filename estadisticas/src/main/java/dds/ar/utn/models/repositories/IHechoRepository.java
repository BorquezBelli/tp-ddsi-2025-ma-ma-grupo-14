package dds.ar.utn.models.repositories;

import dds.ar.utn.models.entities.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IHechoRepository extends JpaRepository<Hecho, String> {

    @Query("""
       SELECT h.provincia.nombre, COUNT(h)
       FROM Coleccion c
       JOIN c.hechos h
       WHERE c.id = :coleccionId AND h.eliminado = false AND c.eliminada = false
       GROUP BY h.provincia.nombre
       ORDER BY COUNT(h) DESC
       """)
    List<Object[]> obtenerProvinciaConMasHechos(@Param("coleccionId") String coleccionId);

    @Query("""
       SELECT h.categoria.nombre, COUNT(h)
       FROM Hecho h
       WHERE h.eliminado = false
       GROUP BY h.categoria.nombre
       ORDER BY COUNT(h) DESC
       """)
    List<Object[]> obtenerCategoriaConMasHechos();


    @Query("""
       SELECT h.provincia.nombre, COUNT(h)
       FROM Hecho h
       WHERE h.categoria.clave = :categoriaId AND h.eliminado = false
       GROUP BY h.provincia.nombre
       ORDER BY COUNT(h) DESC
       """)
    List<Object[]> obtenerProvinciaConMasHechosDeCategoria(@Param("categoriaId") String categoriaId);

    @Query("""
       SELECT FUNCTION('HOUR', h.fecha_acontecimiento), COUNT(h)
       FROM Hecho h
       WHERE h.categoria.clave = :categoriaId AND h.eliminado = false
       GROUP BY FUNCTION('HOUR', h.fecha_acontecimiento)
       ORDER BY COUNT(h) DESC
       """)
    List<Object[]> obtenerHoraConMasHechosDeCategoria(@Param("categoriaId") String categoriaId);



}
