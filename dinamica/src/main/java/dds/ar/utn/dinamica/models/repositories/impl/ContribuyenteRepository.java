package dds.ar.utn.dinamica.models.repositories.impl;

import dds.ar.utn.dinamica.models.entities.Contribuyente;
import dds.ar.utn.dinamica.models.repositories.IContribuyenteRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
//Dead code
@Repository
public class ContribuyenteRepository implements IContribuyenteRepository {
    @Override
    public List<Contribuyente> findAll() {
        return null;
    }

    @Override
    public Contribuyente findById(Long id) {
        return null;
    }

    @Override
    public Contribuyente create(Contribuyente contribuyente) {
        return null;
    }

    @Override
    public void delete(Contribuyente contribuyente) {

    }
}
