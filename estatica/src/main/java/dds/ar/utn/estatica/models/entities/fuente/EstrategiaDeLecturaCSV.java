package dds.ar.utn.estatica.models.entities.fuente;

import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.entities.lector.FactoryLector;
import dds.ar.utn.estatica.models.entities.lector.ILector;
import dds.ar.utn.estatica.models.entities.lector.LectorCSV;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

public class EstrategiaDeLecturaCSV implements EstrategiaDeLectura {
    @Override
    public List<Hecho> leer(MultipartFile archivo){
        ILector lector = FactoryLector.crearLector(archivo);
        if(lector == null){
            return null;
        }
        return lector.leerHechos(archivo);
    }
}
