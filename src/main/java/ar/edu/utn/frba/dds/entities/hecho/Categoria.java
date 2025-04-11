package ar.edu.utn.frba.dds.entities.hecho;

import lombok.Getter;

@Getter
public class Categoria {
    String nombre;
    public Categoria(String nombre) {
        this.nombre = nombre;
    }
}
