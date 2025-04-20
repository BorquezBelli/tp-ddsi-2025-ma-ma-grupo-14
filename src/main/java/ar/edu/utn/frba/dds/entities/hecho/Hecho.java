package ar.edu.utn.frba.dds.entities.hecho;

import ar.edu.utn.frba.dds.entities.coleccion.CriterioDePertenencia;
import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.solicitudDeEliminacion.SolicitudDeEliminacion;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.*;

@Getter @Setter
public class Hecho {

    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Ubicacion ubicacion;
    private LocalDate fecha;

    private Set<Etiqueta> etiquetas;
    private ContenidoMultimedia contenidoMultimedia;
    private Origen origen;
    private Boolean eliminado;
    private List<SolicitudDeEliminacion> solicitudesDeEliminacion;

    public Hecho(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, LocalDate fecha) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fecha = fecha;
        this.eliminado=false;
        this.solicitudesDeEliminacion = new ArrayList<SolicitudDeEliminacion>();
        this.etiquetas = new HashSet<>();
    }

    public boolean cumpleCriterio(CriterioDePertenencia criterioDePertenencia) {
        return criterioDePertenencia.cumpleCriterio(this);
    }

    //metodos auxiliares
    public boolean cumple(ICaracteristica caracteristica) {
        return caracteristica.esCumplidaPor(this);
    }
    public void agregarSolicitudDeEliminacion(SolicitudDeEliminacion solicitudDeEliminacion) {
            solicitudesDeEliminacion.add(solicitudDeEliminacion);
    }

    public boolean esDeCategoria(Categoria unaCategoria) {
        //antes estaba asi: return categoria.esLaMismaCategoriaQue(unaCategoria);
       return categoria.equals(unaCategoria);
    }
    public boolean tieneDescripcion(String unaDescripcion) {
        return unaDescripcion.equals(this.descripcion);
    }
    public boolean tieneEtiqueta(Etiqueta etiqueta) {
        //return etiquetas.contains(etiqueta); //comparamos a exactamente esa etiqueta, o sea, usamos identidad
        //por identificador seria:
        return etiquetas.stream().anyMatch(unaEtiqueta -> unaEtiqueta.esLaMismaEtiquetaQue(etiqueta));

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
        return this.ubicacion.esElMismoLugarQue(unaUbicacion);
    }
    public String getNombreDeCategoria(){
        return categoria.getNombre();
    }
    public double getLatitud(){
        return ubicacion.getLatitud();
    }
    public double getLongitud(){
        return ubicacion.getLongitud();
    }
    public boolean ocurrioEntreFechas(LocalDate fechaBase, LocalDate fechaFinal){return this.fecha.isAfter(fechaBase) && this.fecha.isBefore(fechaFinal);}

    public void mostrarse(){
        System.out.printf("Titulo: %s - Descripcion: %s - Categoría: %s - Ubicacion: ( %f ; %f ) - Fecha: %s %n",this.getTitulo(),this.getDescripcion(),this.getNombreDeCategoria(),this.getLatitud(),this.getLongitud(),this.getFecha().toString());
    }
}

/*
Nota sobre la solucion de fuentes estaticas con csv: A diferencia de la solución con OpenCSV, no necesitamos un campo transitorio categoriaStr porque SistemaDeArchivos crea directamente el objeto Categoria. Modificaremos SistemaDeArchivos para usar CategoriaFactory.
*/

