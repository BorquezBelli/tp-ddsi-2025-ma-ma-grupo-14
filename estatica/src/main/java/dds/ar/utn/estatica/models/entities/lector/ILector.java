package dds.ar.utn.estatica.models.entities.lector;

import dds.ar.utn.estatica.models.entities.Hecho;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

public interface ILector {
    public List<String> interpretarLinea(String linea, char delimitador, char subdivision);
    public List<Hecho> leerHechos(MultipartFile archivo);
}
