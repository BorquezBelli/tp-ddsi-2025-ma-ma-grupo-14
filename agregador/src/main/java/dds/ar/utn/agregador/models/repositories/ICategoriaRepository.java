package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Categoria;

import java.util.Collection;

public interface ICategoriaRepository {

    public Categoria findByNombre(String nombre);
    public void save (String nombre);
    public void delete(String nombre);
    public Collection<Categoria> findAll();
    public Categoria findByNameAndSaveIfNotExist(String nombre);

}
