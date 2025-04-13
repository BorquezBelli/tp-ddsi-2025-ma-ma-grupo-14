package ar.edu.utn.frba.dds.entities.hecho;

import ar.edu.utn.frba.dds.entities.coleccion.Criterio;
import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import lombok.Getter;
import lombok.Setter;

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
    private LocalDate fecha;
    private Origen origen;
    @Setter private Boolean eliminado;
    private List<SolicitudDeEliminacion> solicitudesDeEliminacion;

    public Hecho(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, LocalDate fechaAcontecimiento) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fecha = fechaAcontecimiento;
        this.eliminado=false;
        this.solicitudesDeEliminacion = new ArrayList<SolicitudDeEliminacion>();
        this.etiquetas = new ArrayList<Etiqueta>();
    }

    public boolean cumpleCriterio(Criterio criterioDePertenencia) {
        return criterioDePertenencia.obtenerCaracteristicas().stream().allMatch(this::cumple);
    }

    public boolean cumple(ICaracteristica caracteristica) {
        return caracteristica.esCumplidaPor(this);
    }

    public void agregarSolicitudDeEliminacion(SolicitudDeEliminacion solicitudDeEliminacion) {
            solicitudesDeEliminacion.add(solicitudDeEliminacion);
    }

    public boolean eliminarSolicitudDeEliminacion(SolicitudDeEliminacion solicitudDeEliminacion) {
        return solicitudesDeEliminacion.remove(solicitudDeEliminacion);
    }

    public boolean esDeCategoria(Categoria unaCategoria) {
        return unaCategoria.getNombre().equals(this.categoria.getNombre());
    }

    public boolean tieneDescripcion(String unaDescripcion) {
        return unaDescripcion.equals(this.descripcion);
    }

    public boolean tieneEtiqueta(Etiqueta etiqueta) {
        return etiquetas.contains(etiqueta); //comparamos a exactamente esa etiqueta, o sea, usamos identidad
        //por identificador seria
        //if(unHecho.getEtiquetas().isEmpty()){//no estoy seguro si un hecho puede no tener etiquetas
        //    return false;
        //}
        //return unHecho.getEtiquetas().stream().anyMatch(unaEtiqueta -> unaEtiqueta.getNombreEtiqueta().equalsIgnoreCase(this.etiquetaCaracteristica));
    }

    public void agregarEtiqueta(Etiqueta etiqueta) {
        etiquetas.add(etiqueta);
    }

    public boolean ocurrioElDia(LocalDate unaFecha){
        return this.fecha.equals(unaFecha);
    }

    public boolean esDeOrigen(Origen unaOrigen) {
        return this.origen.equals(unaOrigen);
    }
    public boolean esDeTitulo(String unTitulo) {
        return this.titulo.equalsIgnoreCase(unTitulo);
    }

    public boolean ocurrioEn(Ubicacion unaUbicacion) {
        return unaUbicacion.getLatitud().equals(this.ubicacion.getLatitud()) && unaUbicacion.getLongitud().equals(this.ubicacion.getLongitud());
    }


}

