package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.Categoria;
import lombok.Getter;

@Getter

public class CaracteristicaCategoria implements ICaracteristica {
    Categoria categoria;

    public CaracteristicaCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return unHecho.esDeCategoria(categoria);
    }
}
