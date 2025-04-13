package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
public class Criterio {

    private Set<ICaracteristica> caracteristicas;

    public Criterio(){
        this.caracteristicas = new HashSet<>();
    }

    public boolean agregarCaracteristica(ICaracteristica caracteristica){
        return caracteristicas.add(caracteristica);//devuelve true si lo metio bien
    }

    public boolean cumpleCriterio(Hecho unHecho){
      return this.caracteristicas.stream().allMatch(unHecho::cumple);
    }

}
