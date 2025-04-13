package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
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

    public boolean cumpleCriterio(Hecho unHecho){
      return this.caracteristicas.stream().allMatch(unHecho::cumple);
    }

}
