package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public interface IHechoServiceForSolicitudService {
    void marcarEliminadoPorId(String id);
    Hecho buscarHechoPorId(String id);
}

