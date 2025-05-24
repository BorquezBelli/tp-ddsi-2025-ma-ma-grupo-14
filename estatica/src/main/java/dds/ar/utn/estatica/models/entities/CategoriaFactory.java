package dds.ar.utn.estatica.models.entities;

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
