package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.hecho.Etiqueta;
import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;

@Getter
public class CaracteristicaEtiqueta implements ICaracteristica {

    public CaracteristicaEtiqueta(Etiqueta unaEtiqueta) {
        this.etiqueta = unaEtiqueta;
    }

    Etiqueta etiqueta;

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return unHecho.tieneEtiqueta(etiqueta);
    }
}
