package dds.ar.utn.agregador.models.repositories.impl;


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
    public void save(Hecho hechoNuevo) {
        Hecho hechoViejo = this.findById(hechoNuevo.getId());
        if(hechoViejo!=null) {
            hechoNuevo.setEtiquetas(hechoViejo.getEtiquetas());
            //NO HACE FALTA SETEAR ELIMINADO PORQUE NO HAY FORMA QUE UN HECHO QUE LLEGA DE UNA FUENTE ESTE ELIMINADO
            delete(hechoViejo);
        }else{
            hechos.add(hechoNuevo);
        }
    }

    /*
    public Clima save(Clima clima) {
        if (clima.getId() == null) {
            Long id = idGenerator.getAndIncrement();
            clima.setId(id);
            climas.put(id, clima);
            ciudadToId.put(clima.getCiudad(), id);
        } else {
            climas.put(clima.getId(), clima);
            ciudadToId.put(clima.getCiudad(), clima.getId());
        }
        return clima;
    }
    */


    @Override
    public void delete(Hecho unHecho) {
        this.hechos.remove(unHecho);
    }

    @Override
    public List<Hecho> findAll() {
        return hechos;
    }

    @Override
    public List<Hecho> findByEliminado() {
        return List.of();
    }
}

/*
    public void delete(Hecho unHecho);
    public List<Hecho> findAll();
    public List<Hecho> findByEliminado();
*/
