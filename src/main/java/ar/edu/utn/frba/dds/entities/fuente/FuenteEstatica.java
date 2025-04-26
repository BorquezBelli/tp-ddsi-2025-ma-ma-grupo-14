package ar.edu.utn.frba.dds.entities.fuente;
import ar.edu.utn.frba.dds.entities.fuente.estrategiasDeObtencionDeHechos.EstrategiaDeObtencionDeHechos;
import ar.edu.utn.frba.dds.entities.fuente.estrategiasDeObtencionDeHechos.EstrategiaDeObtencionDeHechosPorCSV;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import lombok.Getter;
import lombok.Setter;

@Getter
public class FuenteEstatica{

    @Setter private String nombre;
    @Getter Set<Hecho> hechos;
    // le paso la ruta a estrategia csv

    @Setter private EstrategiaDeObtencionDeHechos estrategiaDeObtencionDeHechos;

    public FuenteEstatica(String nombre,EstrategiaDeObtencionDeHechos estrategiaDeObtencionDeHechos) {
        this.nombre = nombre;
        this.estrategiaDeObtencionDeHechos = estrategiaDeObtencionDeHechos;
        hechos = estrategiaDeObtencionDeHechos.obtenerHechos(); // le paso la lectura inicial a la estrategia csv
    }


    // le quito el metodo obtener hechos y se lo paso a la estrategia


}