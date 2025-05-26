package ar.edu.utn.frba.dds.entities.hecho;

import java.util.HashMap;
import java.util.Map;

public class CategoriaFactory {

}

//objetivo: Asegura que solo haya una instancia de Categoria por nombre único, normalizando el nombre para evitar duplicados por diferencias de formato minimas.
//method getCategoria: Normaliza el nombre y usa computeIfAbsent para reutilizar o crear instancias.
