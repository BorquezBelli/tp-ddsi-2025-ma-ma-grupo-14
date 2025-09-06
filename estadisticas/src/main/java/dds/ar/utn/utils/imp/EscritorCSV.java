package dds.ar.utn.utils.imp;

import dds.ar.utn.models.entities.Respuestas.Respuesta;
import dds.ar.utn.utils.IEscritorCSV;
import org.springframework.stereotype.Component;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class EscritorCSV implements IEscritorCSV {

    //no me acuerdo bien como era lo de las rutas relativas, pero creo que con 3 "../" alcanza
    private final String carpetaDestino = "../../../resources/csvs";

    private String generarNombreArchivo() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String timestamp = LocalDateTime.now().format(formatter);
        return "estadisticas_" + timestamp + ".csv";
    }

    @Override
    public String escribirArchivoCSV(List<Respuesta> respuestas){

        String nombreArchivo = generarNombreArchivo();
        String rutaCompleta = this.carpetaDestino + "/" + nombreArchivo;

        try(PrintWriter escritor = new PrintWriter(new FileWriter(rutaCompleta, StandardCharsets.UTF_8))){
            escritor.println("CONSULTA,RESPUESTA");

            for (Respuesta respuesta : respuestas) {
                String[] consultaYRespuesta = formatearRespuesta(respuesta);
                escritor.println(consultaYRespuesta[0] + "," + consultaYRespuesta[1]);
            }

        } catch (IOException e) {
            System.err.println("Error al escribir archivo CSV: " + e.getMessage());
            throw new RuntimeException("Error al escribir archivo CSV", e);
        }

        return rutaCompleta;
    }

    private String[] formatearRespuesta(Respuesta respuesta){
        String consulta = "";
        String valorRespuesta = respuesta.getRespuestaPregunta();

        switch(respuesta.getTipoPregunta()){
            case CANTIDAD_SOLICITUDES_SPAM:
                consulta = "Solicitudes marcadas como spam:";
                valorRespuesta = valorRespuesta.replace("Solicitudes marcadas como spam: ", "");
                break;
            case CATEGORIA_MAS_HECHOS:
                consulta = "Categoría con más hechos:";
                valorRespuesta = valorRespuesta.replace("Categoría con más hechos: ", "");
                break;
            case TOP_HORA_DE_CATEGORIA:
                consulta = "Categoría: " + extraerCategoria(valorRespuesta) + " - Hora del día:";
                valorRespuesta = extraerHoraYCantidad(valorRespuesta);
                break;
            case TOP_PROVINCIA_DE_CATEGORIA:
                consulta = "Categoría: " + extraerCategoria(valorRespuesta) + " - Provincia:";
                valorRespuesta = extraerProvinciaYCantidad(valorRespuesta);
                break;
            case TOP_PROVINCIA_COLECCION:
                consulta = "Coleccion: " + extraerColeccion(valorRespuesta) + " - Provincia:";
                valorRespuesta = extraerProvinciaYCantidad(valorRespuesta);
                break;
            default:
                throw new IllegalArgumentException("Tipo de pregunta no soportado");
        }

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