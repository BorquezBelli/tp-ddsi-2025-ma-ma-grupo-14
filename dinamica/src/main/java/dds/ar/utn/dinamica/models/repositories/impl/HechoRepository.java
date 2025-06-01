package dds.ar.utn.dinamica.models.repositories.impl;

import dds.ar.utn.dinamica.models.entities.Hecho;
import dds.ar.utn.dinamica.models.repositories.IHechoRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class HechoRepository implements IHechoRepository {
    private final Map<Long, Hecho> hechos = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public List<Hecho> findAll() {
        return new ArrayList<>(hechos.values());
    }

    @Override
    public Optional<Hecho> findById(Long id) {
        return Optional.ofNullable(hechos.get(id));
    }

    @Override
    public Hecho create(Hecho hecho) {
        Long id = idGenerator.getAndIncrement();
        hecho.setId(id);
        this.hechos.put(id, hecho);
        return hecho;
    }

    @Override
    public void delete(Hecho hecho) {
        this.hechos.remove(hecho);

    }

    @Override
    public Hecho update(Long id, Hecho hecho) {
        if (!hechos.containsKey(id)) {
            return null;
        }
        hecho.setId(id);
        this.hechos.put(id, hecho);
        return hecho;
    }
}
