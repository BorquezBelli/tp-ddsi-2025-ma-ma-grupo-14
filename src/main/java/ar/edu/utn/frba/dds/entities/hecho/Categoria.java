package ar.edu.utn.frba.dds.entities.hecho;

import lombok.Getter;

@Getter
public class Categoria {
    private final String nombre;

    public Categoria(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Categoria categoria = (Categoria) o;
        return nombre.equals(categoria.nombre);
    }

    @Override
    public int hashCode() {
        return nombre.hashCode();
    }

    //objetivo: Encapsula el nombre de la categoría y permite comparaciones en el HashMap de CategoriaFactory.

}
