package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.origenes.Origen;

import java.util.Set;

public interface IOrigenRepository {

    void save(Origen origen);
    void delete(Origen origen);
    Origen findById(String id);
    Set<Origen> findAll();

}
