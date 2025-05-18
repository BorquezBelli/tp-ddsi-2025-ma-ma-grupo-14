package dds.ar.utn.proxy.models.repositories.impl;

import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Repository
public class HechoRepository implements IHechoRepository {
    private final List<Hecho> hechos = new ArrayList<>();


    @Override
    public boolean existsByIdOriginalAndFuente(String id) {
        return hechos.stream().anyMatch(hecho -> hecho.getIdFuente().equals(id));
    }

    @Override
    public void save(Hecho hecho) {
        hechos.add(hecho);
    }

    @Override
    public List<Hecho> findAll() {
        return new ArrayList<>(hechos);
    }

    @Override
    public Hecho buscarPorId(Long id) {
        return hechos.stream().filter(hecho -> Objects.equals(hecho.getIdSistema(), id)).findFirst().orElse(null);
    }
}

