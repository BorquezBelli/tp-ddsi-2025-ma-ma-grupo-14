package dds.ar.utn.dinamica.models.repositories;

import dds.ar.utn.dinamica.models.entities.Contribuyente;

import java.util.List;

public interface IContribuyenteRepository {
    List<Contribuyente> findAll();
    Contribuyente findById(Long id);
    Contribuyente create(Contribuyente contribuyente);
    void delete(Contribuyente contribuyente);
}
