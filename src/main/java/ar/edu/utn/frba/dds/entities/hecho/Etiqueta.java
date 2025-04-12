package ar.edu.utn.frba.dds.entities.hecho;

import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import lombok.Getter;

@Getter
public class Etiqueta {
    String nombreEtiqueta;
    Coleccion hechosEtiquetados;
}
