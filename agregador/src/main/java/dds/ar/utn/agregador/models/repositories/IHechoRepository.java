package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;

import java.util.List;

public interface IHechoRepository {

    public Hecho findById(String id);
    public void save (Hecho unHecho);
    public void delete(Hecho unHecho);
    public List<Hecho> findAll();
}
