package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.repositories.IColeccionRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class ColeccionRepository implements IColeccionRepository {

    private final Map<String,Coleccion> colecciones;

    public ColeccionRepository() {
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
