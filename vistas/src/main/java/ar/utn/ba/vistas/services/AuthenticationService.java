package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.dto.auth.*;
import ar.utn.ba.vistas.exceptions.DuplicateUsernameException;
import ar.utn.ba.vistas.exceptions.ValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

/**
 * Servicio para gestión de alumnos y autenticación delegada
 */
@Service
public class AuthenticationService {

    private static final Logger log = LoggerFactory.getLogger(AuthenticationService.class);
    private final WebClient webClient;
    private final String authServiceUrl;

    //aca podrían estar las urls de agregador, dinamicas y estaticas

    @Autowired
    public AuthenticationService(
            @Value("${auth.service.url}") String authServiceUrl) {
        this.webClient = WebClient.builder().baseUrl(authServiceUrl).build();
        this.authServiceUrl = authServiceUrl;
        //aca se podrían inyectar las urls de agregador, dinamicas y estaticas
    }

    public String findUsuarioById(Long id){

        if(id != null){
            try{
                return webClient.get()
                        .uri("/api/auth/"+id)
                        .retrieve()
                        .bodyToMono(String.class)
                        .block();
            } catch (WebClientResponseException.NotFound e) {
                System.out.println("Usuario no encontrado");
                return null;
            } catch (WebClientResponseException.BadRequest e) {
                System.out.println("Solicitud incorrecta");
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        return null;

    }

    public LogInResponse login(String username, String password) {
        try {
            LogInRequest logInRequest = new LogInRequest(username, password);
            return webClient
                    .post()
                    .uri("/api/auth")
                    .bodyValue(logInRequest)
                    .retrieve()
                    .bodyToMono(LogInResponse.class)
                    .block();
        } catch (WebClientResponseException e) {
            log.error(e.getMessage());
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                return null; // Login fallido - credenciales incorrectas
            }
            // Otros errores HTTP
            throw new RuntimeException("Error en el servicio de autenticación: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new RuntimeException("Error de conexión con el servicio de autenticación: " + e.getMessage(), e);
        }
    }

    public SignUpResponse signUp(SignUpForm signUpForm) {

        this.validarDatosBasicos(signUpForm);

        String username = signUpForm.getUsername();
        String password = signUpForm.getPassword();
        String name = signUpForm.getName();
        String surname = signUpForm.getSurname();

        try {
            SignUpRequest signUpRequest = new SignUpRequest(username, name, surname,password);
            return webClient
                    .post()
                    .uri("/api/auth/sign-up")
                    .bodyValue(signUpRequest)
                    .retrieve()
                    .bodyToMono(SignUpResponse.class)
                    .block();
        } catch (WebClientResponseException e) {
            log.error(e.getMessage());
            if (e.getStatusCode() == HttpStatus.CONFLICT)
                throw new DuplicateUsernameException(username); // Sign-up fallido, ya existe un usuario con ese username
            throw new RuntimeException("Error en el servicio de autenticación: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new RuntimeException("Error de conexión con el servicio de autenticación: " + e.getMessage(), e);
        }
    }

    private void validarDatosBasicos(SignUpForm signUpForm ) {
        ValidationException validationException = new ValidationException("Errores de validación");
        boolean tieneErrores = false;

        if (signUpForm.getName() == null || signUpForm.getName().trim().isEmpty()) {
            validationException.addFieldError("name", "El nombre es obligatorio");
            tieneErrores = true;
        }

        if (signUpForm.getSurname() == null || signUpForm.getSurname().trim().isEmpty()) {
            validationException.addFieldError("surname", "El apellido es obligatorio");
            tieneErrores = true;
        }

        if (signUpForm.getUsername() == null || signUpForm.getUsername() .trim().isEmpty()) {
            validationException.addFieldError("username", "El nombre de usuario es obligatorio");
            tieneErrores = true;
        }

        if (signUpForm.getPassword() == null || signUpForm.getPassword().trim().isEmpty()) {
            validationException.addFieldError("password", "La contraseña es obligatoria");
            tieneErrores = true;
        }

        if (signUpForm.getPasswordConfirm() == null || signUpForm.getPasswordConfirm().trim().isEmpty()) {
            validationException.addFieldError("passwordConfirm", "La contraseña de confirmación es obligatoria");
            tieneErrores = true;
        }

        // Solo si ambas son NO NULAS y diferentes:
        if (signUpForm.getPassword() != null && !signUpForm.getPassword().trim().isEmpty() &&
                signUpForm.getPasswordConfirm() != null && !signUpForm.getPasswordConfirm().trim().isEmpty() &&
                !signUpForm.getPassword().equals(signUpForm.getPasswordConfirm())) {
            validationException.addFieldError("passwordConfirm", "Las contraseñas no coinciden");
            tieneErrores = true;
        }

        if (tieneErrores) {
            throw validationException;
        }
    }


}