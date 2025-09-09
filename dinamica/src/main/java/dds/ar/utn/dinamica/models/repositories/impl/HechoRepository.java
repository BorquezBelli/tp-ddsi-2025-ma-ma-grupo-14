package dds.ar.utn.dinamica.models.repositories.impl;

import dds.ar.utn.dinamica.models.entities.Hecho;
import dds.ar.utn.dinamica.models.repositories.IHechoRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
//Dead code
public class HechoRepository{
    private final Map<Long, Hecho> hechos = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Hecho> findAll() {
        return new ArrayList<>(hechos.values());
    }

    public Optional<Hecho> findById(Long id) {
        return Optional.ofNullable(hechos.get(id));
    }

    public Hecho create(Hecho hecho) {
        Long id = idGenerator.getAndIncrement();
        hecho.setId(id);
        this.hechos.put(id, hecho);
        return hecho;
    }

    public void delete(Hecho hecho) {
        this.hechos.remove(hecho);

    }

    public Hecho update(Long id, Hecho hecho) {
        if (!hechos.containsKey(id)) {
            return null;
        }
        hecho.setId(id);
        this.hechos.put(id, hecho);
        return hecho;
    }
}
