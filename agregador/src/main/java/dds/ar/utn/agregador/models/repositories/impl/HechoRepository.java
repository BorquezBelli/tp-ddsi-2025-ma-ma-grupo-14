package dds.ar.utn.agregador.models.repositories.impl;


import dds.ar.utn.agregador.models.dto.externals.inputs.IHechoInputDTOExternal;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class HechoRepository implements IHechoRepository {

    private final List<Hecho> hechos;

    public HechoRepository() {
        hechos = new ArrayList<Hecho>();
    }

    @Override
    public Hecho findById(String id) {
        return this.hechos.stream().filter(h -> h.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public void save(Hecho unHecho) {
        this.hechos.add(unHecho);
    }

    @Override
    public void saveAllHechos(List<IHechoInputDTOExternal> allHechos) {
        List<Hecho> todosLosHechos = convertirAHechos(allHechos);
        todosLosHechos.forEach(this::save);
    }

    @Override
    public List<Hecho> convertirAHechos(List<IHechoInputDTOExternal> allHechos){
        List<Hecho> todosLosHechos = new ArrayList<>();
        //convertir a hecho de alguna manera
        //va, capaz no hace falta convertir a hecho, capaz el repo puede guardar objetos de una interfaz hecho, qcy lo veo mañana
    }

    @Override
    public void delete(Hecho unHecho) {
        this.hechos.remove(unHecho);
    }

    @Override
    public List<Hecho> findAll() {
        return hechos;
    }
}
