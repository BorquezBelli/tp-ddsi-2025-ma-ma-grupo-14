package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IFuenteRepository extends JpaRepository<Fuente, Long> {

    List<Fuente> findByTipo(TipoDeFuente tipodefuente);

    Fuente findFuenteById(Long id);

    Fuente findByUrl(String url);
}
