package ar.edu.utn.frba.dds.entities.coleccion;

import lombok.Getter;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Criterio {

    private List<ICaracteristica> caracteristicas;

    public Criterio(){
        this.caracteristicas = new ArrayList<>();
    }

    public boolean agregarCaracteristica(ICaracteristica caracteristica){
        return caracteristicas.add(caracteristica);//devuelve true si lo metio bien
    }

    public List<ICaracteristica> obtenerCaracteristicas() { //es una copia de la lista, pero los elementos referenciados son los mismos
        return new ArrayList<>(caracteristicas);
    }
}
