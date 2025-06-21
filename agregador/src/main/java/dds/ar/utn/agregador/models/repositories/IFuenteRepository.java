package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.fuentes.Fuente;

import java.util.ArrayList;
import java.util.List;

public interface IFuenteRepository {


    void agregarFuente(Fuente fuente);

    Fuente findById(Long id);

    void delete(Fuente fuente);

    List<Fuente> findAll();

}
