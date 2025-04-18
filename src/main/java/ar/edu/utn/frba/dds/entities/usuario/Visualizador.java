package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.usuario.permiso.PermisoFactory;
import ar.edu.utn.frba.dds.entities.usuario.rol.Rol;
import ar.edu.utn.frba.dds.entities.usuario.rol.RolFactory;

public class Visualizador extends Rol {

    public Visualizador() {
        super();
        this.agregarPermiso(PermisoFactory.createPermisoNavegarColeccion());
        this.agregarPermiso(PermisoFactory.createPermisoSubirHecho());
        this.agregarPermiso(PermisoFactory.createPermisoNavegarHecho());
        //fijate que no le agrego el permiso de solicitar la eliminacion de un hecho
    }

    @Override
    public void subirHecho(Participante participante, Hecho hecho) {
        //TODO Subir hecho
       participante.setRol(RolFactory.createContribuyente());
    }

    @Override
    public void navegarColeccion(Coleccion coleccion, ICaracteristica... caracteristicas) {
        if(caracteristicas == null || caracteristicas.length == 0){
            coleccion.obtenerHechos().forEach(this::navegarHecho);
        }else{
            coleccion.obtenerHechosFiltrados(caracteristicas).forEach(this::navegarHecho);
        }
    }

    @Override
    public void navegarHecho(Hecho hecho) {
        System.out.printf("Titulo: %s - Descripcion: %s - Categoría: %s - Ubicacion: ( %f ; %f ) - Fecha: %s %n",hecho.getTitulo(),hecho.getDescripcion(),hecho.getNombreDeCategoria(),hecho.getLatitud(),hecho.getLongitud(),hecho.getFecha().toString());
    }

    @Override
    public void solicitarEliminacion(Hecho hecho, String justificacion) {
        throw new UnsupportedOperationException("Los visualizadores no pueden solicitar eliminaciones");
    }

}
