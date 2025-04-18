package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.usuario.rol.Rol;
import ar.edu.utn.frba.dds.entities.usuario.rol.RolFactory;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

public class Participante{ // Clase que representa el contexto (el usuario)

    @Setter @Getter private String nombre;
    @Setter @Getter private String apellido;
    @Setter @Getter private LocalDateTime fechaDeNacimiento;
    @Setter @Getter private Rol rol;

    public Participante() {
        this.rol = RolFactory.createVisualizador(); // Estado inicial
    }

    public void subirHecho(Hecho hecho) {
        rol.subirHecho(this, hecho);
    }

    public void solicitarEliminacion(Hecho hecho, String justificacion) {
        rol.solicitarEliminacion(hecho,justificacion);
    }

    public void navegarColeccion(Coleccion coleccion,ICaracteristica... caracteristicas) {
        rol.navegarColeccion(coleccion,caracteristicas);
    }

    public void navegarHecho(Hecho hecho) {
        rol.navegarHecho(hecho);
    }


}