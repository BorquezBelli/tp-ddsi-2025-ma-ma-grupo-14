package ar.edu.utn.frba.dds.entities.fuente;

import ar.edu.utn.frba.dds.entities.hecho.Categoria;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.Ubicacion;
import lombok.Getter;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Fuente {
    private String nombre;
    @Getter
    private String ubicacionArchivo=null; //puede ser una direccion en el sistema o un url, distinguibles por http
    @Getter
    private List<Hecho> hechosDeFuente=retornarHechosDeFuente();
    Fuente(String ubicacionArchivo) {
        this.ubicacionArchivo = ubicacionArchivo;
    }

    public List<Hecho> retornarHechosDeFuente() {
        String direccion = this.getUbicacionArchivo();
        List<Hecho> hechosAretornar = new ArrayList<>();

        List<List<String>> filas = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(direccion))) { //estructura para procesar CSVs
            while (scanner.hasNextLine()) {
                List<String> campos = new ArrayList<String>();
                try (Scanner scannerFilas = new Scanner(scanner.nextLine())) {
                    scannerFilas.useDelimiter("[^ ],[^ ]");
                    while (scannerFilas.hasNext()) {
                        campos.add(scannerFilas.next());
                    }
                }
                filas.add(campos);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        int cantFilas = filas.size();
        for (int i = 0; i < cantFilas; i++) { //Campos CSV - 0: Titulo, 1: Descripcion, 2: Categoria, 3: Latitud, 4: Longitud, 5: Fecha
            Categoria categoriaHecho = new Categoria(filas.get(i).get(2));
            Double latitudHecho = Double.parseDouble(filas.get(i).get(3));
            Double longitudHecho = Double.parseDouble(filas.get(i).get(4));
            Ubicacion ubicacionHecho = new Ubicacion(latitudHecho,longitudHecho);
            LocalDate fechaHecho = LocalDate.parse(filas.get(i).get(5));
            Hecho hechoAgregado = new Hecho(filas.get(i).get(0),filas.get(i).get(1),categoriaHecho,ubicacionHecho,fechaHecho);
            hechosAretornar.add(hechoAgregado);
        }
        return hechosAretornar;
    };
}