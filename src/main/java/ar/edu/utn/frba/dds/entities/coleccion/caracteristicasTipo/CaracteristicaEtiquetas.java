package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.hecho.Etiqueta;
import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;

import java.util.List;

@Getter
public class CaracteristicaEtiquetas  implements ICaracteristica {
    String etiquetaCaracteristica;

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        if(unHecho.getEtiquetas().isEmpty()){//no estoy seguro si un hecho puede no tener etiquetas
            return false;
        }
        return unHecho.getEtiquetas().stream().anyMatch(unaEtiqueta -> unaEtiqueta.getNombreEtiqueta().equalsIgnoreCase(this.etiquetaCaracteristica));
    }
}
