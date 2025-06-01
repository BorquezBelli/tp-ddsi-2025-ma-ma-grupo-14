package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.datos.HechoData;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;

import java.util.List;

public interface IHechoRepository {

    public Hecho findById(IdHecho idHecho);
    public Hecho save (Hecho hecho);
    public void delete(Hecho unHecho);
    public List<Hecho> findAll();
    public List<Hecho> findByEliminado(Boolean eliminado);
}
