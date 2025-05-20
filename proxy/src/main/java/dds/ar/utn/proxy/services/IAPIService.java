package dds.ar.utn.proxy.services;

import dds.ar.utn.proxy.models.entities.Hecho;

import java.util.List;

public interface IAPIService {
    List<Hecho> buscarTodosLosHechos();
    Hecho buscarHechoPorID(Long id);
}
