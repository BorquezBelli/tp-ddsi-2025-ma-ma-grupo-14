package dds.ar.utn.dinamica.models.repositories;

import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.models.entities.Hecho;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface IHechoRepository {
    List<Hecho> findAll();
    Hecho findById(Long id);
    Hecho create(Hecho hecho);
    void delete(Long id);
    Hecho update(Long id, Hecho hecho); //para modificar
}
