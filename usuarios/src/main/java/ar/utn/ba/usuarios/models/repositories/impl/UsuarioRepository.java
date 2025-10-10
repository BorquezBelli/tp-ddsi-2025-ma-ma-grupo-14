package ar.utn.ba.usuarios.models.repositories.impl;

import ar.utn.ba.usuarios.models.entities.Usuario;
import ar.utn.ba.usuarios.models.repositories.IUsuarioRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UsuarioRepository implements IUsuarioRepository {
    @Override
    public Optional<Usuario> findByNombreDeUsuario(String nombreDeUsuario) {
        return Optional.empty();
    }
}
