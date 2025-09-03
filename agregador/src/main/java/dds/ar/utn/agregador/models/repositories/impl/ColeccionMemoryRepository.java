package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.repositories.IColeccionRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class ColeccionMemoryRepository implements IColeccionRepository {

    private final Map<String,Coleccion> colecciones;

    public ColeccionMemoryRepository() {
        colecciones = new HashMap<>();
    }

    @Override
    public Coleccion findByHandle(String handle) {
        return this.colecciones.get(handle);
    }

    @Override
    public void save(Coleccion coleccion) {
        colecciones.put(coleccion.getHandle(), coleccion);
    }

    @Override
    public void delete(Coleccion coleccion) {
        colecciones.remove(coleccion.getHandle());
    }

    @Override
    public List<Coleccion> findAll() {
        return colecciones.values().stream().toList();
    }
}
