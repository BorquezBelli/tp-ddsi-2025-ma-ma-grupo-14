package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICondicion;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.Categoria;
import lombok.Getter;

@Getter

public class CondicionCategoria implements ICondicion {
    Categoria categoria;

    public CondicionCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return this.categoria.equals(unHecho.getCategoria());
    }

}
