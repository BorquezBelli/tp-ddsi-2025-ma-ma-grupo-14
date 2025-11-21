package dds.ar.utn.estatica.models.entities.lector;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;

public class FactoryLector {
    public static ILector crearLector(MultipartFile archivo) {
        ILector lector = null;
        String nombreArchivo = archivo.getOriginalFilename();
        if (nombreArchivo != null) {
            String extension = nombreArchivo.substring(nombreArchivo.lastIndexOf('.'));
            switch (extension) {
                case ".csv": lector = new LectorCSV(); break;
                default: throw new RuntimeException("No soportado todavia");
            }
            return lector;
        }
        return null;
    }
}
