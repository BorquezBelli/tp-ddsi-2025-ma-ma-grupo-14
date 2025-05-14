package dds.ar.utn.agregador.models.entities.colecciones;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.Getter;

import java.util.*;

@Getter
public class CriterioDePertenencia {

    private List<ICondicion> condiciones;

    public CriterioDePertenencia(){
        this.condiciones = new ArrayList<>();
    }

    public boolean agregarCondiciones(ICondicion ... condiciones){
        if(condiciones != null && condiciones.length > 0){
            return this.condiciones.addAll(Arrays.asList(condiciones));//devuelve true si lo metio bien
        }else{
            return false;
        }
    }

    public boolean cumpleCriterio(Hecho unHecho){
      return this.condiciones.stream().allMatch(unHecho::cumple);
    }

}
