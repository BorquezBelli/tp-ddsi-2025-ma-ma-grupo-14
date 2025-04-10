package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

public class Usuario{ // Clase que representa el contexto (el usuario)

    @Setter @Getter private String nombre;
    @Setter @Getter private String apellido;
    @Setter @Getter private LocalDateTime fechaDeNacimiento;
    @Setter @Getter private Rol rol;

    public Usuario() {
        this.rol = new Visualizador(this); // Estado inicial
    }

    public void subirHecho(Hecho hecho) {
        rol.subirHecho(hecho);
    }

    public void solicitarEliminacion(Hecho hecho, String justificacion) {
        rol.solicitarEliminacion(hecho,justificacion);
    }

    public void navergarHecho(Hecho hecho) {
        //todo
    }

    public void navegarColeccion(Coleccion coleccion) {
        //todo
    }


}

