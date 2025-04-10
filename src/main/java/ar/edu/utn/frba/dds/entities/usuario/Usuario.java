package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

public class Usuario{ // Clase que representa el contexto (el usuario)


    @Setter @Getter private String nombre;
    @Setter @Getter private String apellido;
    @Setter @Getter private LocalDateTime fechaDeNacimiento;
    @Setter @Getter private IRol rol;

    public Usuario() {
        this.rol = new Visualizador(this); // Estado inicial
    }

    public void subirHecho(Hecho hecho) {
        rol.subirHecho(hecho);
    }

    public void solicitarEliminacion(Hecho hecho) {
        rol.solicitarEliminacion(hecho);
    }


}

