package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import dds.ar.utn.agregador.models.dto.externals.inputs.IHechoInputDTOExternal;

import java.util.List;

public interface IHechoRepository {

    public Hecho findById(String id);
    public void save (Hecho unHecho);
    public void saveAllHechos(List<IHechoInputDTOExternal> allHechos);
    public List<Hecho> convertirAHechos(List<IHechoInputDTOExternal> allHechos);
    public void delete(Hecho unHecho);
    public List<Hecho> findAll();
}
