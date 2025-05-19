package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.datos.HechoData;

import java.util.List;

public interface IHechoRepository {

    public Hecho findById(String id);
    public Hecho save (Hecho hecho);
    public void delete(Hecho unHecho);
    public List<Hecho> findAll();
    public List<Hecho> findByEliminado(Boolean eliminado);
}
