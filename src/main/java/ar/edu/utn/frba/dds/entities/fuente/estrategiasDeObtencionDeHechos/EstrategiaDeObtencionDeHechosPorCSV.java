package ar.edu.utn.frba.dds.entities.fuente.estrategiasDeObtencionDeHechos;

import ar.edu.utn.frba.dds.entities.fuente.LectorDeCSV;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;

import java.util.*;

public class EstrategiaDeObtencionDeHechosPorCSV implements EstrategiaDeObtencionDeHechos {

    private final String path;

    public EstrategiaDeObtencionDeHechosPorCSV(String path){
        this.path = path;
    }

    @Override
    public Set<Hecho> obtenerHechos() {
        // Leer el CSV usando LectorDeCSV
        List<Hecho> hechosLeidos = LectorDeCSV.leerArchivoCSV(path);
        //es Lista (contiene repetidos) que vamos a mapear y transformar en HashSet

        // mapa para manejar duplicados por título
        Map<String, Hecho> hechosPorTitulo = new HashMap<>();

        // piso los que tienen titulo duplicado
        for (Hecho hecho : hechosLeidos) {
            hechosPorTitulo.put(hecho.getTitulo(), hecho);
        }

        // Devuelve un conjunto con los hechos únicos
        return new HashSet<>(hechosPorTitulo.values());
    }
    //leer archivo inicialmente

     /*

    Propósito: Lee el CSV usando LectorDeCSV y devuelve un Set<Hecho>, sobrescribiendo hechos con títulos repetidos.

    Method obtenerHechos: ¿como lo hace?
    Llama a LectorDeCSV.leerArchivo para obtener la lista de hechos.
    Usa un HashMap para almacenar hechos con el título como clave, sobrescribiendo los duplicados.
    Convierte los valores del mapa en un HashSet para devolver un conjunto.
    
    */

}
