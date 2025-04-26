package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICondicion;
import ar.edu.utn.frba.dds.entities.hecho.Etiqueta;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;

@Getter
public class CondicionEtiqueta implements ICondicion {

    public CondicionEtiqueta(Etiqueta unaEtiqueta) {
        this.etiqueta = unaEtiqueta;
    }

    Etiqueta etiqueta;

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return unHecho.getEtiquetas().stream().anyMatch(unaEtiqueta -> unaEtiqueta.esLaMismaEtiquetaQue(etiqueta));
    }
}