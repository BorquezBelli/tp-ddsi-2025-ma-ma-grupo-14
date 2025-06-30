package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.entities.origenes.Origen;
import dds.ar.utn.agregador.models.repositories.IOrigenRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
public class OrigenRepository implements IOrigenRepository {

    private final Map<String,Origen> origenes;

    public OrigenRepository() {
        this.origenes = new HashMap<>();
    }

    @Override
    public void save(Origen origen) {
        origenes.put(origen.getId(),origen);
    }

    @Override
    public void delete(Origen origen) {
        origenes.remove(origen.getId());
    }

    @Override
    public Origen findById(String id) {
        return origenes.get(id);
    }

    @Override
    public Set<Origen> findAll() {
        return new HashSet<>(origenes.values());
    }
}
