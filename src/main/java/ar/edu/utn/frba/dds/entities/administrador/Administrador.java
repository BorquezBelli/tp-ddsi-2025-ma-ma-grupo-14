package ar.edu.utn.frba.dds.entities.administrador;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.fuente.Fuente;
import ar.edu.utn.frba.dds.entities.hecho.Etiqueta;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.solicitudDeEliminacion.SolicitudDeEliminacion;
import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.coleccion.CriterioDePertenencia;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Set;

public class Administrador {
    @Getter
    private String nombre;

    public Administrador(String nombre) {
        this.nombre = nombre;
    }

    public CriterioDePertenencia crearCriterioDePertenencia(ICaracteristica... caracteristica){
        CriterioDePertenencia criterioDePertenencia = new CriterioDePertenencia();
        for (ICaracteristica c : caracteristica) {
            criterioDePertenencia.agregarCaracteristica(c);
        }
        return criterioDePertenencia;
    };

    public Coleccion crearColeccion(String titulo,String descripcion, Fuente fuente, CriterioDePertenencia criterioDePertenencia){
        return new Coleccion(titulo,descripcion, fuente, criterioDePertenencia);
    };

    public Set<Hecho> importarHechos(Fuente fuenteImportadora){
        return fuenteImportadora.obtenerHechos();
    }

    public boolean evaluarSolicitudDeEliminacion(SolicitudDeEliminacion solicitudAEvaluar, Boolean fueAceptada, LocalDateTime fechaYHoraDeEvaluacion){
        return solicitudAEvaluar.serEvaluada(fueAceptada,fechaYHoraDeEvaluacion);
    };

    public void etiquetarHecho(Hecho hecho, Etiqueta etiqueta){
        hecho.agregarEtiqueta(etiqueta);
    }

}
