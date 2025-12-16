package dds.ar.utn.estatica.models.entities.lector;

import org.springframework.web.multipart.MultipartFile;

public class FactoryLector {
    public static ILector crearLector(MultipartFile archivo) {
        ILector lector;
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
