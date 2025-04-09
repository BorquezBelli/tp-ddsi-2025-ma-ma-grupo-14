package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.Hecho.Hecho;
import ar.edu.utn.frba.dds.entities.administrador.Administrador;
import ar.edu.utn.frba.dds.entities.fuente.Fuente;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


@Getter @Setter
public class Coleccion {
    private String titulo;
    private String descripcion;
    private Fuente fuente;
    private List<Hecho> hechos;
    private Criterio criterioDePertenencia;
    private List<Hecho> hechosDeLaFuente;
    private Administrador administradorCreador;

    public Coleccion(String titulo, String descripcion, Fuente fuente, Criterio criterioDePertenencia, Administrador administrador){
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fuente = fuente;
        this.hechos = new ArrayList<>();
        this.hechosDeLaFuente = new ArrayList<>();
        this.criterioDePertenencia = criterioDePertenencia;
        this.administradorCreador = administrador;
        this.filtrarFuentePorCriterio();
    }

    public void cambiarCriterio(Criterio nuevoCriterio){
        this.criterioDePertenencia = nuevoCriterio;
        this.filtrarFuentePorCriterio();
    }

    public List<Hecho> filtrarFuentePorCriterio(){
        this.hechosDeLaFuente = administradorCreador.retornarHechosDeFuente(this.fuente);
        this.hechos = this.hechosDeLaFuente.stream().filter(hecho -> hecho.cumpleCriterio(this.criterioDePertenencia)).collect(Collectors.toList());
        return this.hechos; //Este retorno es para los TEST
    }


}
