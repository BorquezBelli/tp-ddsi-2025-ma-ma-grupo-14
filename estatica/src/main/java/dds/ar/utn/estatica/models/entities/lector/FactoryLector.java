package dds.ar.utn.estatica.models.entities.lector;

import java.io.File;

public class FactoryLector {
    public static ILector crearLector(String archivo) {
        ILector lector = null;
        String extension = archivo.substring(archivo.lastIndexOf('.'));
        switch (extension) {
            case ".csv": lector = new LectorCSV(); break;
            default: throw new RuntimeException("No soportado todavia");
        }
        return lector;
    }
}
