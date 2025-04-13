package ar.edu.utn.frba.dds.entities.fuente;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

public abstract class Fuente { //es una clase abstracta porque no se instancia
    @Getter @Setter public String nombre;
    public List<Hecho> hechos;
    public List<Hecho> obtenerHechos(){
        return hechos;
    }

}
