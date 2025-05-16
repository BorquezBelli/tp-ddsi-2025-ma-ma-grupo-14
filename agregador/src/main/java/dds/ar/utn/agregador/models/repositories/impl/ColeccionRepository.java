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
    public Coleccion findById(Long id) {
        return this.colecciones.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public void save(Coleccion coleccion) {
        coleccion.setId((long) this.colecciones.size());
        this.colecciones.add(coleccion);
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
