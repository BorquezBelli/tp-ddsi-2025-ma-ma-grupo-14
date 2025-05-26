package dds.ar.utn.dinamica.models.repositories.impl;

import dds.ar.utn.dinamica.models.entities.Hecho;
import dds.ar.utn.dinamica.models.repositories.IHechoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class HechoRepository implements IHechoRepository {
    private List<Hecho> hechos;

    @Override
    public List<Hecho> findAll() {

        return null;
    }

    @Override
    public Hecho findById(Long id) {

        return null;
    }

    @Override
    public Hecho create(Hecho hecho) {

        return null;
    }

    @Override
    public void delete(Hecho hecho) {
        this.hechos.remove(hecho);

    }

    @Override
    public Hecho update(Long id, Hecho hecho) {

        return null;
    }
}
