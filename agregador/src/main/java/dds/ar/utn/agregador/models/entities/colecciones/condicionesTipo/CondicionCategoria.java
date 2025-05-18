package dds.ar.utn.agregador.models.entities.colecciones.condicionesTipo;

import dds.ar.utn.agregador.models.entities.colecciones.ICondicion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.Categoria;
import lombok.Getter;

@Getter

public class CondicionCategoria implements ICondicion {
    private final Categoria categoria;

    public CondicionCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean esCumplidaPor(Hecho unHecho) {
        return unHecho.getCategoria().getId().longValue() == this.categoria.getId().longValue();
    }
}
