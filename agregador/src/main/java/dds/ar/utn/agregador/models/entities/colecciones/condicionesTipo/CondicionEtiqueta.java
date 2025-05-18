package dds.ar.utn.agregador.models.entities.colecciones.condicionesTipo;

import dds.ar.utn.agregador.models.entities.colecciones.ICondicion;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.Getter;

@Getter
public class CondicionEtiqueta implements ICondicion {

    public CondicionEtiqueta(Etiqueta unaEtiqueta) {
        this.etiqueta = unaEtiqueta;
    }

    private final Etiqueta etiqueta;

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return unHecho.getEtiquetas().stream().anyMatch(unaEtiqueta -> unaEtiqueta.esLaMismaEtiquetaQue(etiqueta));
    }
}