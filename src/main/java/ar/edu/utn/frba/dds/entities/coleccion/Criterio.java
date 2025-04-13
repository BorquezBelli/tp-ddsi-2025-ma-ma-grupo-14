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

    public List<ICaracteristica> getCaracteristicas() {
        return new ArrayList<>(caracteristicas);
    }
}
