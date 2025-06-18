package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public interface IHechoForSolicitudService {
    public void marcarEliminadoPorIdHecho(IdHecho idHecho);
    public Hecho buscarHechoPorIdHecho(IdHecho idHecho);
}
