package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.dto.externals.inputs.HechoInputDTOExternal;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import java.util.List;

public interface IHechoRepository {

    public Hecho findById(String id);
    public void save (Hecho unHecho);
    public void delete(Hecho unHecho);
    public List<Hecho> findAll();
    public List<Hecho> findByEliminado();
}
