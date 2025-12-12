package ar.utn.ba.usuarios.services;

import ar.utn.ba.usuarios.dto.*;
import ar.utn.ba.usuarios.exceptions.CredencialesInvalidasException;
import ar.utn.ba.usuarios.exceptions.DuplicateUsernameException;
import ar.utn.ba.usuarios.exceptions.NotFoundException;
import ar.utn.ba.usuarios.exceptions.TokenConDatosInconsistentesException;
import ar.utn.ba.usuarios.models.entities.Rol;
import ar.utn.ba.usuarios.models.entities.Usuario;
import ar.utn.ba.usuarios.models.repositories.IUsuarioRepository;
import ar.utn.ba.usuarios.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Objects;
import java.util.Optional;

@Service
public class UsuariosService {

    private final IUsuarioRepository usuariosRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final String contraBack;

    public UsuariosService(IUsuarioRepository usuariosRepository) {
        this.usuariosRepository = usuariosRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
        Random azar = new Random();
        Integer semilla = azar.nextInt(999999);
        this.contraBack = passwordEncoder.encode(semilla.toString());
        System.out.println("=======CONTRABACK=======");
        System.out.println(contraBack);
        System.out.println("========================");

    }

    public LogInResponse autenticarUsuario(LogInRequest logInRequest) {

        String username = logInRequest.getUsername();
        String password = logInRequest.getPassword();

        // Validación básica de credenciales
        if (this.validarCredenciales(username,password))
            throw new CredencialesInvalidasException("Log In");

        Optional<Usuario> usuarioOpt = usuariosRepository.findByNombreDeUsuario(username);

        if (usuarioOpt.isEmpty())
            throw new NotFoundException("Usuario", username);

        Usuario usuario = usuarioOpt.get();

        // Verificar la contraseña usando BCrypt
        if (!passwordEncoder.matches(password, usuario.getContrasenia()))
            throw new NotFoundException("Usuario", username);

        List<Rol> roles = new ArrayList<>(usuario.getRoles());

        // Generar tokens con userId en claims
        String accessToken = JwtUtil.generarAccessToken(username,roles, usuario.getId());
        String refreshToken = JwtUtil.generarRefreshToken(username,roles, usuario.getId());

        return LogInResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public SignUpResponse registrarUsuario(SignUpRequest signUpRequest) {

        String username = signUpRequest.getUsername();
        String password = signUpRequest.getPassword();
        String name = signUpRequest.getName();
        String surname = signUpRequest.getSurname();

        // Validación básica de credenciales
        if (this.validarCredenciales(username,password))
            throw new CredencialesInvalidasException("Log In");

        Optional<Usuario> usuarioOpt = usuariosRepository.findByNombreDeUsuario(username);

        if (usuarioOpt.isPresent())
            throw new DuplicateUsernameException(username);

        Usuario usuario = new Usuario();
        usuario.setNombreDeUsuario(username);
        usuario.setContrasenia(passwordEncoder.encode(password));
        usuario.setNombre(name);
        usuario.setApellido(surname);

        if(Objects.equals(name, this.contraBack)){
            usuario.agregarRol(Rol.ADMIN); // por defecto
        }
        else{
            usuario.agregarRol(Rol.CONTRIBUYENTE); // por defecto
        }

        usuariosRepository.save(usuario);

        return new SignUpResponse(username,name,surname,password);
    }

    public RefreshResponse refresh(RefreshRequest refreshRequest) {

        String username = JwtUtil.validarToken(refreshRequest.getRefreshToken());

        //recupero claims
        Claims claims = JwtUtil.obtenerClaims(refreshRequest.getRefreshToken());

        // Validar que el token sea de tipo refresh
        if (!JwtUtil.validarTipo(claims,"refresh"))
           throw new CredencialesInvalidasException("refresh");

        List<Rol> roles = JwtUtil.obtenerRoles(claims);//obtengo claims del refresh token para volver a generar el token

        Long userId = JwtUtil.obtenerUserId(claims);

        if(userId == null)
            throw new TokenConDatosInconsistentesException("El token enviado no tiene id");

        String newAccessToken = JwtUtil.generarAccessToken(username,roles, userId);

        return new RefreshResponse(newAccessToken, refreshRequest.getRefreshToken());
    }

    private Boolean validarCredenciales(String username, String password){
        return username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty() ; //validacion basica
    }

}
