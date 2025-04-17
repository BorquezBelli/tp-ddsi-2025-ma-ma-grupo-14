package ar.edu.utn.frba.dds.entities.administrador;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.fuente.Fuente;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.SolicitudDeEliminacion;
import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.coleccion.Criterio;
import ar.edu.utn.frba.dds.entities.fuente.FuenteEstatica;
import lombok.Getter;

import java.util.List;
import java.util.Set;

public class Administrador {
    @Getter
    private String nombre;

    public Administrador(String nombre) {
        this.nombre = nombre;
    }

    public Criterio crearCriterioDePertenencia(ICaracteristica... caracteristica){
        Criterio criterio = new Criterio();
        for (ICaracteristica c : caracteristica) {
            criterio.agregarCaracteristica(c);
        }
        return criterio;
    };

    public Coleccion crearColeccion(String titulo,String descripcion, Fuente fuente, Criterio criterioDePertenencia){
        return new Coleccion(titulo,descripcion, fuente, criterioDePertenencia);
    };

    public Set<Hecho> importarHechos(Fuente fuenteImportadora){
        return fuenteImportadora.obtenerHechos();
    }

    public boolean evaluarSolicitudDeEliminacion(SolicitudDeEliminacion solicitudAEvaluar, Boolean fueAceptada){
        return solicitudAEvaluar.serEvaluada(fueAceptada);
    };


}
