package ar.edu.utn.frba.dds.entities.hecho;

import lombok.Setter;

@Setter
public class Etiqueta {
    private String nombre;
    private String descripcion;

    public Etiqueta(String nombre) {
        this.nombre = nombre;
    }
}