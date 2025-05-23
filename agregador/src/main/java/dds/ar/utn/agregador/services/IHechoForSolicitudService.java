package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public interface IHechoForSolicitudService {
    public void marcarEliminadoPorIdAlfanumerico(String idAlfanumerico);
    public Hecho buscarHechoPorIdAlfanumerico(String idAlfanumerico);
}