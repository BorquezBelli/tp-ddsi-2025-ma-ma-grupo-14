package ar.edu.utn.frba.dds.entities.fuente;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import lombok.Getter;
import lombok.Setter;

@Getter
public class FuenteEstatica{

    @Setter private String nombre;
    private Set<Hecho> hechos;
    private final String rutaArchivo;

    public FuenteEstatica(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        hechos = this.leerArchivo(); //es un HASH SET
    }

    public Set<Hecho> leerArchivo() {
        // Leer el CSV usando LectorDeCSV
        List<Hecho> hechosLeidos = LectorDeCSV.leerArchivoCSV(rutaArchivo);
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

    /*

Propósito: Lee el CSV usando LectorDeCSV y devuelve un Set<Hecho>, sobrescribiendo hechos con títulos repetidos.

Method obtenerHechos: ¿como lo hace?
Llama a LectorDeCSV.leerArchivo para obtener la lista de hechos.
Usa un HashMap para almacenar hechos con el título como clave, sobrescribiendo los duplicados.
Convierte los valores del mapa en un HashSet para devolver un conjunto.
*/
}