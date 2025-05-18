package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.repositories.IColeccionRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ColeccionRepository implements IColeccionRepository {

    private final List<Coleccion> colecciones;

    public ColeccionRepository() {
        colecciones = new ArrayList<Coleccion>();
    }

    @Override
    public Coleccion findByHandle(String Handle) {
        return this.colecciones.stream().filter(h -> h.getHandle().equals(Handle)).findFirst().orElse(null);
    }

    @Override
    public void save(Coleccion coleccion) {
        if(coleccion.getHandle() != null){
            //pisar la coleccion que ya esta
        }else{
            //todo establecer handle(string alfanumerico)
            colecciones.add(coleccion);
        }
        //todo establecer handle(string alfanumerico)

    }

    @Override
    public void delete(Coleccion coleccion) {
        this.colecciones.remove(coleccion);
    }

    @Override
    public List<Coleccion> findAll() {
        return colecciones;
    }
}
