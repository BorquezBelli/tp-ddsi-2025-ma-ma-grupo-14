package ar.edu.utn.frba.dds.entities.usuario.rol;

import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.usuario.Participante;
import ar.edu.utn.frba.dds.entities.usuario.permiso.IPermiso;

import java.util.HashSet;
import java.util.Set;

public abstract class Rol {

    public Rol(){
        permisos=new HashSet<>();
    }

    private Set<IPermiso> permisos;

    public boolean tienePermiso(Class<? extends IPermiso> permisoEspecifico) {
        return permisos.stream().anyMatch(permisoEspecifico::isInstance);
    }
    //En Java, cuando definis un parámetro de tipo Class<? extends T>, el término extends se usa de manera genérica para indicar que la clase debe ser una subclase de T o implementar la interfaz T. Esto aplica tanto para herencia de clases (extends) como para implementación de interfaces (implements).

    public void agregarPermiso(IPermiso permisoEspecifico) {
        permisos.add(permisoEspecifico);
    }

    public abstract void subirHecho(Participante participante, Hecho hecho);
    public abstract void navegarColeccion(Coleccion coleccion, ICaracteristica... caracteristicas);
    public abstract void solicitarEliminacion(Hecho hecho, String justificacion);
    public abstract void navegarHecho(Hecho hecho);
}
