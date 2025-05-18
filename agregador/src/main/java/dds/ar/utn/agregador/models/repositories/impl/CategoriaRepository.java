package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Categoria;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Repository
public class CategoriaRepository implements ICategoriaRepository {

    private final Map<String,Categoria> categorias;

    public CategoriaRepository() {
        this.categorias = new HashMap<>();
    }

    @Override
    public Categoria findByNombre(String nombre) {
        //todo normalizar el nombre, o eso lo hace service?
        //todo verificar que este computado, o eso lo hace service?
        return categorias.get(nombre);
    }

    @Override
    public void save(String nombre) {
        //todo normalizar el nombre, o eso lo hace service?
        categorias.computeIfAbsent(nombre,Categoria::new);
    }

    @Override
    public void delete(String nombre) {
        ///todo normalizar el nombre, o eso lo hace service?
        categorias.remove(nombre);
    }

    @Override
    public Collection<Categoria> findAll() {
        return categorias.values();
    }
}
