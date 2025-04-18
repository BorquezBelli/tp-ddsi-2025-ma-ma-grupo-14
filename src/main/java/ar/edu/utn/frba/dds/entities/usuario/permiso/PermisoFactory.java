package ar.edu.utn.frba.dds.entities.usuario.permiso;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.usuario.Usuario;

public class PermisoFactory {

   public static PermisoSolicitarEliminacion createPermisoSolicitarEliminacion() {
       return new PermisoSolicitarEliminacion();
   }

   public static PermisoNavegarColeccion createPermisoNavegarColeccion() {
       return new PermisoNavegarColeccion();
   }

   public static PermisoSubirHecho createPermisoSubirHecho() {
       return new PermisoSubirHecho();
   }

   public static PermisoNavegarHecho createPermisoNavegarHecho() {
       return new PermisoNavegarHecho();
   }

}
