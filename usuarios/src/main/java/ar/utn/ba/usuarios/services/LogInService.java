package ar.utn.ba.usuarios.services;

import ar.utn.ba.usuarios.exceptions.NotFoundException;
import ar.utn.ba.usuarios.models.entities.Usuario;
import ar.utn.ba.usuarios.models.repositories.IUsuarioRepository;
import ar.utn.ba.usuarios.utils.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LogInService {

    private final IUsuarioRepository usuariosRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public LogInService(IUsuarioRepository usuariosRepository) {
        this.usuariosRepository = usuariosRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public Usuario autenticarUsuario(String username, String password) {
        Optional<Usuario> usuarioOpt = usuariosRepository.findByNombreDeUsuario(username);

        if (usuarioOpt.isEmpty()) {
            throw new NotFoundException("Usuario", username);
        }

        Usuario usuario = usuarioOpt.get();

        // Verificar la contraseña usando BCrypt
        if (!passwordEncoder.matches(password, usuario.getContrasenia())) {
            throw new NotFoundException("Usuario", username);
        }

        return usuario;
    }

    public String generarAccessToken(String username) {
        return JwtUtil.generarAccessToken(username);
    }

    public String generarRefreshToken(String username) {
        return JwtUtil.generarRefreshToken(username);
    }

}
