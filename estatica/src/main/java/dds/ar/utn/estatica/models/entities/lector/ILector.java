package dds.ar.utn.estatica.models.entities.lector;

import dds.ar.utn.estatica.models.entities.Hecho;

import java.util.List;

public interface ILector {
    public List<Hecho> obtenerHechos(String path);
}
