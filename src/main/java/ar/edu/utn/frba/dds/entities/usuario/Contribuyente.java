package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.SolicitudDeEliminacion;
import ar.edu.utn.frba.dds.entities.usuario.permiso.PermisoFactory;
import ar.edu.utn.frba.dds.entities.usuario.rol.Rol;

public class Contribuyente extends Rol {

    public Contribuyente() {
        super();
        this.agregarPermiso(PermisoFactory.createPermisoNavegarColeccion());
        this.agregarPermiso(PermisoFactory.createPermisoSubirHecho());
        this.agregarPermiso(PermisoFactory.createPermisoSolicitarEliminacion());
        this.agregarPermiso(PermisoFactory.createPermisoNavegarHecho());
    }

    @Override
    public void subirHecho(Participante participante, Hecho hecho) {
        //TODO Subir hecho
    }

    @Override
    public void navegarColeccion(Coleccion coleccion, ICaracteristica... caracteristicas) {
        if(caracteristicas == null || caracteristicas.length == 0){
            coleccion.obtenerHechos().forEach(this::navegarHecho);//TODO arreglar
        }else{
            coleccion.obtenerHechosFiltrados(caracteristicas).forEach(this::navegarHecho);
        }
    }

    @Override
    public void navegarHecho(Hecho hecho) {
        System.out.printf("Titulo: %s - Descripcion: %s - Categoría: %s - Ubicacion: ( %f ; %f ) - Fecha: %s %n",hecho.getTitulo(),hecho.getDescripcion(),hecho.getNombreDeCategoria(),hecho.getLatitud(),hecho.getLongitud(),hecho.getFecha().toString());
    }

    public void solicitarEliminacion(Hecho hecho, String justificacion){
        SolicitudDeEliminacion solicitudDeEliminacion;
        try{
            solicitudDeEliminacion = new SolicitudDeEliminacion(hecho,justificacion);
            hecho.agregarSolicitudDeEliminacion(solicitudDeEliminacion);
        } catch (IllegalArgumentException  e) {
            //todo advertencia de que una justificacion debe tener al menos 500 caracteres: reintentar o cancelar
            boolean repetir=true; //queda implementacion para mas adelante, le preguntamos al usuario si quiere intentar de nuevo o no
            if(repetir)
                this.solicitarEliminacion(hecho,justificacion);
        }
    }
}
