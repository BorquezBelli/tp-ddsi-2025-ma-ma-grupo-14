package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.repositories.IColeccionRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class ColeccionMemoryRepository {

    private final Map<String,Coleccion> colecciones;

    public ColeccionMemoryRepository() {
        colecciones = new HashMap<>();
    }

    public Coleccion findByHandle(String handle) {
        return this.colecciones.get(handle);
    }

    public void save(Coleccion coleccion) {
        colecciones.put(coleccion.getId(), coleccion);
    }

    public void delete(Coleccion coleccion) {
        colecciones.remove(coleccion.getId());
    }

    public List<Coleccion> findAll() {
        return colecciones.values().stream().toList();
    }
}
