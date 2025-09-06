package dds.ar.utn.estadisticas.utils.imp;
import dds.ar.utn.estadisticas.utils.IEscritorCSV;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class EscritorCSV implements IEscritorCSV {
    private final String carpetaDestino;

    public EscritorCSV(String unaCarpeta) {
        this.carpetaDestino = unaCarpeta;
    }

    private String generarNombreArchivo() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String timestamp = LocalDateTime.now().format(formatter);
        return "estadisticas_" + timestamp + ".csv";
    }

    @Override
    public String escribirArchivoCSV(String... valores){

        String nombreArchivo = generarNombreArchivo();
        String rutaCompleta = this.carpetaDestino + "/" + nombreArchivo;

        try(PrintWriter escritor = new PrintWriter(new FileWriter(rutaCompleta, StandardCharsets.UTF_8))){
            StringBuilder linea = new StringBuilder();
            for (int i = 0; i < valores.length; i++) {
                String valor = valores[i];
                linea.append(valor);
                if (i < valores.length - 1) {
                    linea.append(",");
                }
            }
            escritor.println(linea.toString());
        } catch (IOException e) {
            System.err.println("Error al escribir archivo CSV: " + e.getMessage());
        }

        return rutaCompleta;
    }
}