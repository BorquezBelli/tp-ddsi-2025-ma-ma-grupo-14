package ar.edu.utn.frba.dds.entities.hecho;

import ar.edu.utn.frba.dds.entities.coleccion.Criterio;
import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import lombok.Getter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
public class Hecho {
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Ubicacion ubicacion;
    private List<Etiqueta> etiquetas;
    private ContenidoMultimedia contenidoMultimedia;
    private LocalDate fechaAcontecimiento;
    private Origen origen;
    private Boolean eliminado;
    private List<SolicitudDeEliminacion> solicitudesDeEliminacion;

    public Hecho(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, LocalDate fechaAcontecimiento) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaAcontecimiento = fechaAcontecimiento;
        this.solicitudesDeEliminacion = new ArrayList<SolicitudDeEliminacion>();
    }

    public boolean cumpleCriterio(Criterio criterioDePertenencia) {
    //    criterioDePertenencia.getCaracteristicas().stream().forAll(caracteristica -> this.cumple(caracteristica));
        return true; //TODO:tiene que devolver si se cumple o no
    }

    public boolean cumple(ICaracteristica caracteristica) {
        return caracteristica.esCumplidaPor(this);
    }

    public void addSolicitudDeEliminacion(SolicitudDeEliminacion solicitudDeEliminacion) {
            solicitudesDeEliminacion.add(solicitudDeEliminacion);
    }
}

