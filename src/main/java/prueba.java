import ar.edu.utn.frba.dds.entities.fuente.SistemaDeArchivos;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class prueba {
    public static void main(String[] args) throws IOException {
        System.out.println("Hello, World!");
        String directorioActualDeTrabajo = System.getProperty("user.dir");
        System.out.println(directorioActualDeTrabajo);
        SistemaDeArchivos.leerArchivoCSV("src/main/java/ar/edu/utn/frba/dds/entities/fuente/desastres_naturales_argentina.csv");
    }
}



