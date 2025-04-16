import ar.edu.utn.frba.dds.entities.fuente.SistemaDeArchivos;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class prueba {
    public static void main(String[] args) throws IOException {
        System.out.println("Hello, World!");
        SistemaDeArchivos.leerArchivo("2025-tpa-ma-ma-grupo-14/src/main/java/ar/edu/utn/frba/dds/entities/fuente/desastres_naturales_argentina.csv");
    }
}



