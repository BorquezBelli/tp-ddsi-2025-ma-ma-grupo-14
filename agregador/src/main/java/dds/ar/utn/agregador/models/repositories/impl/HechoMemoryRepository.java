package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;



public class HechoMemoryRepository implements IHechoRepository {

    private final Map<String,Hecho> hechos;

    public HechoMemoryRepository() {
        hechos = new HashMap<>();
    }

    @Override
    public Hecho findById(String id) {
        return hechos.get(id);
    }

    @Override
    public Hecho save(Hecho hecho) {
        hechos.put(hecho.getId(), hecho);
        return hecho;
    }

    @Override
    public void delete(Hecho hecho) {
        hecho.setEliminado(true);
        this.save(hecho);
    }

    @Override
    public List<Hecho> findAll() {
        return new ArrayList<>(hechos.values());
    }

    @Override
    public List<Hecho> findByEliminado(Boolean eliminado) {
        return this.findAll().stream().filter(h->h.getEliminado()==eliminado).collect(Collectors.toList());
    }
}