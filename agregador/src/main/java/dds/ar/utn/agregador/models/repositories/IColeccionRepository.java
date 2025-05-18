package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;

import java.util.List;

public interface IColeccionRepository {

    public Coleccion findByHandle(String id);
    public void save (Coleccion coleccion);
    public void delete(Coleccion coleccion);
    public List<Coleccion> findAll();

}
