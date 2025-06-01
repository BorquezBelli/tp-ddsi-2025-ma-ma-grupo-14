package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.entities.hechos.metaDatos.IDTransformer;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import org.springframework.stereotype.Repository;
import org.springframework.util.IdGenerator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Repository
public class HechoRepository implements IHechoRepository {

    private final Map<String,Hecho> hechos;

    public HechoRepository() {
        hechos = new HashMap<>();
    }

    @Override
    public Hecho findById(IdHecho idHecho) {
        return hechos.get(IDTransformer.transformID(idHecho));
    }

    @Override
    public Hecho save(Hecho hecho) {
        hechos.put(hecho.getIdAlfanumerico(), hecho);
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