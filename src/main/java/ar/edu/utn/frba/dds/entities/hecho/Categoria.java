package ar.edu.utn.frba.dds.entities.hecho;

import lombok.Getter;

@Getter
public class Categoria {
    private String nombre;
    public Categoria(String nombre) {
        this.nombre = nombre;
    }

    public boolean esLaMismaCategoriaQue(Categoria otraCategoria){
        return this.nombre.equals(otraCategoria.getNombre());
    }
}
