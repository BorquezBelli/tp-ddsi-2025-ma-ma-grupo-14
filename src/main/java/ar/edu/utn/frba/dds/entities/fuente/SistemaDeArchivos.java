package ar.edu.utn.frba.dds.entities.fuente;

import ar.edu.utn.frba.dds.entities.hecho.Categoria;
import ar.edu.utn.frba.dds.entities.hecho.CategoriaFactory;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.Ubicacion;
import lombok.Getter;

import java.io.*;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaDeArchivos {
    @Getter
    private static String ubicacionHechosEliminados= Paths.get("2025-tpa-ma-ma-grupo-14","src","main","java","ar","edu","utn","frba","dds","entities","fuente","hechos_eliminados.csv").toAbsolutePath().toString();

    public static List<String> interpreteDeLineas(String linea){
        if(!linea.contains("\"")){
           return List.of(linea.split(","));
        }
        if(linea.startsWith("\"")) {
            linea = linea.replaceFirst("\"", "");
        }
        String textos = linea.replaceAll(",-[0-9].*", "");
        String numeros = linea.replaceAll("[0-9A-Za-z \"].*[a-zA-Z\\.],","");
        List<String> textosSeparados = new ArrayList<>(List.of(textos.split("\",\"|,\"|\\.,|\",")));
        List<String> numerosSeparados = List.of(numeros.split(","));
        textosSeparados.addAll(numerosSeparados);
        return textosSeparados;
    }
    public static List<Hecho> leerArchivo(String direccionArchivo) {
        List<Hecho> hechosAretornar = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(direccionArchivo))) { //estructura para procesar CSVs
            scanner.nextLine();
            while (scanner.hasNextLine()) {
                String lineaCSV = scanner.nextLine();
                List<String> hechosCSV = SistemaDeArchivos.interpreteDeLineas(lineaCSV);
                String tituloHecho = hechosCSV.get(0);
                String descripcionHecho = hechosCSV.get(1);
                if(tituloHecho.contains(",")){
                    tituloHecho = "\""+tituloHecho+"\"";
                }
                if(descripcionHecho.contains(",")){
                    descripcionHecho = "\""+descripcionHecho+"\"";
                }
                Categoria categoriaHecho = CategoriaFactory.getCategoria(hechosCSV.get(2));
                Double latitudHecho = Double.parseDouble(hechosCSV.get(3));
                Double longitudHecho = Double.parseDouble(hechosCSV.get(4));
                Ubicacion ubicacionHecho = new Ubicacion(latitudHecho,longitudHecho);
                DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate fechaHecho = LocalDate.parse(hechosCSV.get(5),formatoFecha);
                Hecho hechoAgregado = new Hecho(tituloHecho,descripcionHecho,categoriaHecho,ubicacionHecho,fechaHecho);
                hechosAretornar.add(hechoAgregado);
            }
        } catch (FileNotFoundException e) { throw new RuntimeException(e); }
        return hechosAretornar;
    }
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
        } catch (IOException e) { throw new RuntimeException(e); }
        return SistemaDeArchivos.leerArchivo(SistemaDeArchivos.ubicacionHechosEliminados);
    }
}