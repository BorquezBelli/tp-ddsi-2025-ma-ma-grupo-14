package dds.ar.utn.utils.imp;

import dds.ar.utn.models.entities.Respuestas.Respuesta;
import dds.ar.utn.utils.IEscritorCSV;
import org.springframework.stereotype.Component;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class EscritorCSV implements IEscritorCSV {

    private final String carpetaDestino = "./csvs";

    private String generarNombreArchivo() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String timestamp = LocalDateTime.now().format(formatter);
        return "estadisticas_" + timestamp + ".csv";
    }

    @Override
    public String escribirArchivoCSV(List<Respuesta> respuestas){

        File carpeta = new File(carpetaDestino);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        String nombreArchivo = generarNombreArchivo();
        String rutaCompleta = carpetaDestino + "/" + nombreArchivo;

        try(PrintWriter escritor = new PrintWriter(new OutputStreamWriter(new FileOutputStream(rutaCompleta), StandardCharsets.UTF_8))){

            escritor.println("CONSULTA,RESPUESTA");

            for (Respuesta respuesta : respuestas) {
                String[] consultaYRespuesta = formatearRespuesta(respuesta);
                escritor.println(consultaYRespuesta[0] + "," + consultaYRespuesta[1]);
            }

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al escribir archivo CSV", e);
        }

        return rutaCompleta;
    }

    private String[] formatearRespuesta(Respuesta respuesta){
        String consulta = respuesta.getTipoPregunta().toString();
        String valorRespuesta = respuesta.getRespuestaPregunta();


        return new String[]{consulta, valorRespuesta};
    }
    private String extraerCategoria(String respuestaPregunta) {
        return respuestaPregunta.split(" - ")[0].replace("Categoría: ", "").trim();
    }
    private String extraerColeccion(String respuestaPregunta) {
        return respuestaPregunta.split(" - ")[0].replace("Coleccion: ", "").trim();
    }
    private String extraerHoraYCantidad(String respuestaPregunta) {
        return respuestaPregunta.split(" - ")[1].replace("Hora del día: ", "").trim();
    }
    private String extraerProvinciaYCantidad(String respuestaPregunta) {
        return respuestaPregunta.split(" - ")[1].replace("Provincia: ", "").trim();
    }
}