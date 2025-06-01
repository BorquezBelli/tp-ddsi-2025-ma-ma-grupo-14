package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;

public interface IHechoForSolicitudService {
    public void marcarEliminadoPorIdHecho(IdHecho idHecho);
    public Hecho buscarHechoPorIdHecho(IdHecho idHecho);
}
