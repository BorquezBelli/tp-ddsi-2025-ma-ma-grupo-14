package ar.edu.utn.frba.dds.entities.hecho;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Etiqueta {
    private String nombre;
    private String descripcion;

    public Etiqueta(String nombre) {
        this.nombre = nombre;
    }

    public boolean esLaMismaEtiquetaQue(Etiqueta etiqueta){
        return this.nombre.equals(etiqueta.getNombre());
    }
}