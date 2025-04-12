package ar.edu.utn.frba.dds.entities.administrador;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.SolicitudDeEliminacion;
import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.coleccion.Criterio;
import ar.edu.utn.frba.dds.entities.fuente.Fuente;
import lombok.Getter;

import java.util.List;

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

    public Coleccion crearColeccion(String titulo, String descripcion, Fuente fuente, Criterio criterioDePertenencia){
        Coleccion coleccionCreada = new Coleccion(titulo, descripcion, fuente, criterioDePertenencia);
        return coleccionCreada;
    };
    public List<Hecho> importarHechos(Fuente fuenteImportadora){
        List<Hecho> hechosImportados = fuenteImportadora.retornarHechosDeFuente();
        //TODO: agregar los hechos importados a la lista general de hechos (pertenece al main)
        return hechosImportados;
    }

    public boolean evaluarSolicitudDeEliminacion(SolicitudDeEliminacion solicitudAEvaluar, Boolean fueAceptada){
        return solicitudAEvaluar.serEvaluada(fueAceptada);
    };


}
