package ar.edu.utn.frba.dds.entities.administrador;

import ar.edu.utn.frba.dds.entities.Hecho.Hecho;
import ar.edu.utn.frba.dds.entities.Hecho.SolicitudDeEliminacion;
import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.coleccion.Criterio;
import ar.edu.utn.frba.dds.entities.fuente.Fuente;
import lombok.Getter;

import java.util.List;
import java.util.ArrayList;

public class Administrador {
    @Getter
    private String nombre;
    public Coleccion crearColeccion(String titulo, String descripcion, Fuente fuente, Criterio criterioDePertenencia){
        Coleccion coleccionCreada = new Coleccion(titulo, descripcion, fuente, criterioDePertenencia, this);
        return coleccionCreada;
    };
    public List<Hecho> importarHechos(Fuente fuenteImportadora){return new ArrayList<>();} //TODO: importar desde CSV (donde se guarda?);
    public Boolean solicitudDeEliminacionAceptada(SolicitudDeEliminacion solicitudAevaluar, Boolean aceptacion){return aceptacion;};

    public List<Hecho> retornarHechosDeFuente(Fuente fuente) {
        return new ArrayList<>(); //TODO: Leer los hechos de la fuente CSV y retornarlos para usos posteriores
        //Retornar hechos de la fuente
    };
}
