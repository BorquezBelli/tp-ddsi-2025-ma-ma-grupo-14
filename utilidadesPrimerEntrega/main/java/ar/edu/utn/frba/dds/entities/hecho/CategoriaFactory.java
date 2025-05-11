package ar.edu.utn.frba.dds.entities.hecho;

import java.util.HashMap;
import java.util.Map;

public class CategoriaFactory {
    private static final Map<String, Categoria> categorias = new HashMap<>();

    public static Categoria getCategoria(String nombre) {
        if (nombre == null) {
            nombre = "";
        }
        String nombreNormalizado = nombre.trim().toLowerCase(); //se entiende mejor si guardo la normalizacion en nombreNormalizado
        return categorias.computeIfAbsent(nombreNormalizado, Categoria::new); //genera nueva instancia si no hay una con el mismo nombre normalizado
    }
}

//objetivo: Asegura que solo haya una instancia de Categoria por nombre único, normalizando el nombre para evitar duplicados por diferencias de formato minimas.
//method getCategoria: Normaliza el nombre y usa computeIfAbsent para reutilizar o crear instancias.
