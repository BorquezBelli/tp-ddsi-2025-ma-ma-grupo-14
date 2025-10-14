package dds.ar.utn.estatica.models.entities.fuente;

import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.entities.lector.FactoryLector;
import dds.ar.utn.estatica.models.entities.lector.ILector;
import dds.ar.utn.estatica.models.entities.lector.LectorCSV;

import java.io.File;
import java.util.List;

public class EstrategiaDeLecturaCSV implements EstrategiaDeLectura {
    @Override
    public List<Hecho> leer(String ruta_archivo){
        ILector lector = FactoryLector.crearLector(ruta_archivo);
        return lector.leerHechos(ruta_archivo);
    }
}
