package dds.ar.utn.estatica.models.entities;

import lombok.Getter;
import lombok.Setter;

public class Categoria {
    private final String nombre;
    @Getter @Setter private Long categoriaId;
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
