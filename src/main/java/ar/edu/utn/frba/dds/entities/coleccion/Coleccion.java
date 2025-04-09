package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.Hecho.Hecho;
import ar.edu.utn.frba.dds.entities.fuente.Fuente;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Coleccion {
    private String titulo;
    private String descripcion;
    private Fuente fuente;
    private List<Hecho> hechos;
    private Criterio criterioDePertenencia;

    public Coleccion(String titulo, String descripcion, Fuente fuente, Criterio criterioDePertenencia){
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fuente = fuente;
        this.hechos = new ArrayList<>();
        this.criterioDePertenencia = criterioDePertenencia;
    }

    public void cambiarCriterio(Criterio nuevoCriterio){
        //ADEMAS DE CAMBIAR EL CRITERIO HAY QUE VOLVER A FILTRAR TODAS LAS COSAS DE LA
    }


}
