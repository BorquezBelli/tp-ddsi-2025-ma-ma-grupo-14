package dds.ar.utn.estatica.models.entities.fuente;

import dds.ar.utn.estatica.models.entities.Hecho;

import java.io.File;
import java.util.List;

public interface EstrategiaDeLectura {
    public List<Hecho> leer(String ruta_archivo);
}
