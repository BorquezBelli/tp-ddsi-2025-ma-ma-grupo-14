package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;

import java.util.*;

@Getter
public class CriterioDePertenencia {

    private Set<ICondicion> condiciones;

    public CriterioDePertenencia(){
        this.condiciones = new HashSet<>();
    }

    public boolean agregarCondiciones(ICondicion ... condiciones){
        return this.condiciones.addAll(Arrays.asList(condiciones));//devuelve true si lo metio bien
    }

    public boolean cumpleCriterio(Hecho unHecho){
      return this.condiciones.stream().allMatch(unHecho::cumple);
    }

}
