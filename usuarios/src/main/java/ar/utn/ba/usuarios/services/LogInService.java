package ar.utn.ba.usuarios.services;

import ar.utn.ba.usuarios.models.repositories.IUsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LogInService {

    private final IUsuarioRepository usuariosRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public LogInService(IUsuarioRepository usuariosRepository) {
        this.usuariosRepository = usuariosRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }
}
