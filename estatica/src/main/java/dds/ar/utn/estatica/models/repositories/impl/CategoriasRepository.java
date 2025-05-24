package dds.ar.utn.estatica.models.repositories.impl;

import dds.ar.utn.estatica.models.entities.Categoria;
import dds.ar.utn.estatica.models.repositories.ICategoriasRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CategoriasRepository implements ICategoriasRepository {
    private List<Categoria> categorias;

    public CategoriasRepository() {
        this.categorias = new ArrayList<>();
    }
    @Override
    public List<Categoria> findAll() {
        return this.categorias;
    }

    @Override
    public Categoria findById(Long id) {
        return this.categorias
                .stream()
                .filter(categoria -> categoria.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Categoria findByName(String nombre) {
        return this.categorias
                .stream()
                .filter(categoria -> categoria.getNombre().equals(nombre))
                .findFirst()
                .orElse(null);
    }


    @Override
    public void save(Categoria categoria) {
        this.categorias.add(categoria);
    }

    @Override
    public void delete(Categoria categoria) {
        this.categorias.remove(categoria);
    }

}
