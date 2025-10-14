package dds.ar.utn.models.repositories;


import dds.ar.utn.models.entities.Respuestas.Respuesta;
import dds.ar.utn.models.entities.Respuestas.TipoPregunta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IRespuestaRepository extends JpaRepository<Respuesta, Long> {

    Optional<Respuesta> findTopByTipoPreguntaAndColeccionId(TipoPregunta tipo, String coleccionId);

    Optional<Respuesta> findTopByTipoPregunta(TipoPregunta tipo);

    Optional<Respuesta> findTopByTipoPreguntaAndCategoriaId(TipoPregunta tipo, String categoriaId);

    List<Respuesta> findAllByOrderByTipoPreguntaAsc();
}
