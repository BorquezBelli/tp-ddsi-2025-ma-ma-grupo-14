package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.fuente.Fuente;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


@Getter @Setter
public class Coleccion {
    private String titulo;
    private String descripcion;
    private Fuente fuente;
    private Criterio criterioDePertenencia;


    public Coleccion(String titulo,String descripcion, Fuente fuente, Criterio criterioDePertenencia){
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fuente = fuente;
        this.criterioDePertenencia = criterioDePertenencia;
    }

    public void cambiarCriterio(Criterio nuevoCriterio){ //los criterios los crean los administradores por afuera
        this.criterioDePertenencia = nuevoCriterio;
    }

    public List<Hecho> obtenerHechos(){ //devuelve los hechos de la fuente que cumplen con el criterio de pertenencia
        return fuente.obtenerHechos().stream().filter(hecho -> !hecho.getEliminado() && hecho.cumpleCriterio(this.criterioDePertenencia)).collect(Collectors.toList());
    }

    public List<Hecho> obtenerHechosFiltrados(ICaracteristica ... caracteristicas) {
        return this.obtenerHechos().stream().filter(hecho -> Arrays.stream(caracteristicas).allMatch(hecho::cumple)).collect(Collectors.toList());
    }
}
