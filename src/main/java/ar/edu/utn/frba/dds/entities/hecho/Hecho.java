package ar.edu.utn.frba.dds.entities.hecho;

import ar.edu.utn.frba.dds.entities.coleccion.Criterio;
import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Hecho {
    @Getter
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Ubicacion ubicacion;
    private List<Etiqueta> etiquetas;
    private ContenidoMultimedia contenidoMultimedia;
    private Date fechaAcontecimiento;
    private Origen origen;
    private Boolean eliminado;
    private List<SolicitudDeEliminacion> solicitudesDeEliminacion;

    public Hecho() {//por ahora asi queda el constructor
        this.solicitudesDeEliminacion = new ArrayList<SolicitudDeEliminacion>();
    }

    public boolean cumpleCriterio(Criterio criterioDePertenencia) {
    //    criterioDePertenencia.getCaracteristicas().stream().forAll(caracteristica -> this.cumple(caracteristica));
    }

    public boolean cumple(ICaracteristica caracteristica) {
        return caracteristica.esCumplidaPor(this);
    }

    public void addSolicitudDeEliminacion(SolicitudDeEliminacion solicitudDeEliminacion) {
            solicitudesDeEliminacion.add(solicitudDeEliminacion);
    }
}

