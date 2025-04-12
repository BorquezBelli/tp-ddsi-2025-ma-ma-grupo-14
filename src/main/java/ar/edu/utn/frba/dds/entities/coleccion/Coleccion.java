package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.administrador.Administrador;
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
    private List<Hecho> hechosDeLaFuente;


    public Coleccion(String titulo, String descripcion, Fuente fuente, Criterio criterioDePertenencia){
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fuente = fuente;
        this.hechosDeLaFuente = new ArrayList<>();
        this.criterioDePertenencia = criterioDePertenencia;
        this.obtenerHechos();
    }

    public void cambiarCriterio(Criterio nuevoCriterio){
        this.criterioDePertenencia = nuevoCriterio;
        this.obtenerHechos();
    }

    public List<Hecho> obtenerHechos(){
        this.hechosDeLaFuente = fuente.retornarHechosDeFuente().stream().filter(hecho -> !hecho.getEliminado()).collect(Collectors.toList());
        return this.hechosDeLaFuente.stream().filter(hecho -> hecho.cumpleCriterio(this.criterioDePertenencia)).collect(Collectors.toList());
    }



    public List<Hecho> devolverColeccionFiltrada(ICaracteristica ... caracteristicas) {
        return this.obtenerHechos().stream().filter(hecho -> Arrays.stream(caracteristicas).allMatch(hecho::cumple)).collect(Collectors.toList());
    }
}
