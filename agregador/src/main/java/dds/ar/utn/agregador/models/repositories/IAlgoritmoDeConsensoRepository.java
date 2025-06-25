package dds.ar.utn.agregador.models.repositories;

import dds.ar.utn.agregador.models.entities.colecciones.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.IAlgoritmoDeConsenso;

import java.util.List;

public interface IAlgoritmoDeConsensoRepository {

    IAlgoritmoDeConsenso getAlgoritmoDeConsenso(Consenso consenso);
    List<IAlgoritmoDeConsenso> findAll();
}
