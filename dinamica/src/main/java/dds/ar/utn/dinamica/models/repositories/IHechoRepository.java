package dds.ar.utn.dinamica.models.repositories;

import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.models.entities.Hecho;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface IHechoRepository {
    List<Hecho> findAll();
    Optional<Hecho> findById(Long id);
    Hecho create(Hecho hecho);
    void delete(Hecho hecho);
    Hecho update(Long id, Hecho hecho); //para modificar
}
