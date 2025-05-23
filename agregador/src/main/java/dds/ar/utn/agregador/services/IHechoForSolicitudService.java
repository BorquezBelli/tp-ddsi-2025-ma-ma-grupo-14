package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public interface IHechoForSolicitudService {
    public void deleteById(String idAlfanumerico);
    public Hecho findHechoByIdAlfanumerico(String idAlfanumerico);
}
