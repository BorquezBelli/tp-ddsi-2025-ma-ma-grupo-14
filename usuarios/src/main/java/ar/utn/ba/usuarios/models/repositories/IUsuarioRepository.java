package ar.utn.ba.usuarios.models.repositories;

import ar.utn.ba.usuarios.models.entities.Usuario;

import java.util.Optional;

public interface IUsuarioRepository {

    public Optional<Usuario> findByNombreDeUsuario(String nombreDeUsuario);
}
