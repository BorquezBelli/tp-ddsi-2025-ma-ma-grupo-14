package dds.ar.utn.estatica.models.repositories.impl;

import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.repositories.IHechosRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class HechosRepository implements IHechosRepository {
    private List<Hecho> hechos;

    public HechosRepository() {
        this.hechos = new ArrayList<>();
    }
    @Override
    public List<Hecho> findAll() {
        return this.hechos;
    }

    @Override
    public Hecho findById(Long id) {
        return this.hechos
                .stream()
                .filter(hecho -> hecho.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void save(Hecho hecho) {
        this.hechos.add(hecho);
    }

    @Override
    public void delete(Hecho hecho) {
        this.hechos.remove(hecho);
    }
}
