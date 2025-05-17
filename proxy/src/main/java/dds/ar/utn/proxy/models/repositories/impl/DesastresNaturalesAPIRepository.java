package dds.ar.utn.proxy.models.repositories.impl;

import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IDesastresNaturalesAPIRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Repository
public class DesastresNaturalesAPIRepository implements IDesastresNaturalesAPIRepository {
    private List<Hecho> hechos; //Despues va a ser una BD

    public DesastresNaturalesAPIRepository(){this.hechos = new ArrayList<>();}


    //Lo hago asi full rupestre sin pensar mucho porq despues va a ser una BD y me imagino que voy a tirar toda la logica que piense
    @Override
    public void guardarHechos(List<Hecho> listaHechos) {
        List<Hecho> hechosNuevos = listaHechos.stream().filter(hechoNuevo -> hechos.stream().noneMatch(h->h.getId().equals(hechoNuevo.getId()))).toList();
        hechos.addAll(hechosNuevos);
    }

    @Override
    public List<Hecho> devolverTodos() {
        return hechos.stream().filter(hecho -> !hecho.getEliminado()).toList();
    }

    @Override
    public Hecho buscarPorId(Long id) {
        return hechos.stream().filter(hecho -> Objects.equals(hecho.getId(), id)).findFirst().orElse(null);
    }
}
