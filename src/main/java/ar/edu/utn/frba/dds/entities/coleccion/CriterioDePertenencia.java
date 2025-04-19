package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;

import java.util.*;

@Getter
public class CriterioDePertenencia {

    private Set<ICaracteristica> caracteristicas;

    public CriterioDePertenencia(){
        this.caracteristicas = new HashSet<>();
    }

    public boolean agregarCaracteristica(ICaracteristica ... caracteristicas){
        return this.caracteristicas.addAll(Arrays.asList(caracteristicas));//devuelve true si lo metio bien
    }

    public boolean cumpleCriterio(Hecho unHecho){
      return this.caracteristicas.stream().allMatch(unHecho::cumple);
    }

}
