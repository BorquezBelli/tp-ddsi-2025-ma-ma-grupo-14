package dds.ar.utn.proxy.models.fuentes;

import dds.ar.utn.proxy.models.entities.Hecho;

import java.util.List;

public interface IFuenteBase {
    List<Hecho> buscarTodosLosHechos();
    List<Hecho> buscarTodosLosHechosDe(String tipoDeFuente);
    List<Hecho> buscarTodosLosHechosDeLaFuente(String tipoDeFuente, String idFuente);
}
