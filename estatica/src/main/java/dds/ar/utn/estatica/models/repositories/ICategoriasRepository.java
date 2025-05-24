package dds.ar.utn.estatica.models.repositories;

import dds.ar.utn.estatica.models.entities.Categoria;
import dds.ar.utn.estatica.models.entities.Hecho;

import java.util.List;

public interface ICategoriasRepository {
    public Categoria findById(Long id);
    public List<Categoria> findAll();

    public Categoria findByName(String nombre);

    public void save(Categoria categoria);
    public void delete(Categoria categoria);

}
