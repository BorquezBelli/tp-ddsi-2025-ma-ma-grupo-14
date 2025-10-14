package ar.utn.ba.usuarios.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name="usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="nombre")
    private String nombre;

    @Column(name="apellido")
    private String apellido;

    @Column(name="nombreDeUsuario")
    private String nombreDeUsuario;

    @Column(name="contrasenia")
    private String contrasenia;

    @Enumerated(EnumType.STRING)
    @ElementCollection()
    @CollectionTable(name = "usuario_rol",
            joinColumns = @JoinColumn(name = "usuario_id",referencedColumnName="id")
    )
    @Column(name = "rol")
    private List<Rol> roles = new ArrayList<>();

    public void agregarRol(Rol rol) {
        this.roles.add(rol);
    }


}
