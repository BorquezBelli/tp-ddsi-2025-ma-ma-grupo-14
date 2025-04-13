package ar.edu.utn.frba.dds.entities.fuente;

import ar.edu.utn.frba.dds.entities.hecho.Categoria;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.Ubicacion;
import lombok.Getter;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaDeArchivos {
    @Getter
    private static String ubicacionHechosEliminados="hechosEliminados.csv";
    public static List<Hecho> leerArchivo(String direccionArchivo) {
        List<Hecho> hechosAretornar = new ArrayList<>();

        List<List<String>> filas = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(direccionArchivo))) { //estructura para procesar CSVs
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
    public static List<Hecho> actualizarHechosEliminados(List<Hecho> hechosAeliminar) {
        try(FileWriter apendice = new FileWriter(SistemaDeArchivos.ubicacionHechosEliminados, true);
        BufferedWriter bufferEscritura = new BufferedWriter(apendice);){
            for (Hecho hecho : hechosAeliminar) {
                String tituloHecho = hecho.getTitulo();
                String descripcionHecho = hecho.getDescripcion();
                String categoriaHecho = hecho.getCategoria().getNombre();
                String latitudHecho = hecho.getUbicacion().getLatitud().toString();
                String longitudHecho = hecho.getUbicacion().getLongitud().toString();
                String fechaHecho = hecho.getFecha().toString();
                char sep =',';
                bufferEscritura.write(tituloHecho+sep+descripcionHecho+sep+categoriaHecho+sep+latitudHecho+sep+longitudHecho+sep+fechaHecho+"\n");
            }
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
        return SistemaDeArchivos.leerArchivo(SistemaDeArchivos.ubicacionHechosEliminados);
    }
}
