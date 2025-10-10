package ar.utn.ba.usuarios.models.entities;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Usuario {

    private Long id;
    private String nombreDeUsuario;
    private String contrasenia;;
    private List<Rol> roles;

    public Usuario() {
        this.roles = new ArrayList<>();
    }

    public void agregarPermiso(Rol rol) {
        this.roles.add(rol);
    }
}
