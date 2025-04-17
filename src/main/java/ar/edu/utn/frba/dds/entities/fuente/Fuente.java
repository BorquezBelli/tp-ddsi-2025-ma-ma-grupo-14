package ar.edu.utn.frba.dds.entities.fuente;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Set;

public abstract class Fuente { //es una clase abstracta porque no se instancia
    @Getter @Setter public String nombre;
    public Set<Hecho> hechos;
    public Set<Hecho> obtenerHechos(){
        return hechos;
    }

}
