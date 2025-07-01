package dds.ar.utn.estatica.models.repositories;

import dds.ar.utn.estatica.models.entities.Hecho;

import java.util.List;

public interface IHechosRepository {
    public Hecho findById(Long id);
    public List<Hecho> findAll();
    public void save(Hecho hecho);
    public void mark(Long id, String marca);
    public void delete(Long id);
}
