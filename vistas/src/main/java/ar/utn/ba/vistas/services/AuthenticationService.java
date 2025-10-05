package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.dto.auth.AuthResponseDTO;
import ar.utn.ba.vistas.dto.auth.RolesDTO;
import ar.utn.ba.vistas.services.internal.WebApiCallerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.Map;

/**
 * Servicio para gestión de alumnos y autenticación delegada
 */
@Service
public class AuthenticationService {

    private static final Logger log = LoggerFactory.getLogger(AuthenticationService.class);
    private final WebClient webClient;
    private final WebApiCallerService webApiCallerService;
    private final String authServiceUrl;

    //aca podrían estar las urls de agregador, dinamicas y estaticas

    @Autowired
    public AuthenticationService(
            WebApiCallerService webApiCallerService,
            @Value("${auth.service.url}") String authServiceUrl) {
        this.webClient = WebClient.builder().build();
        this.webApiCallerService = webApiCallerService;
        this.authServiceUrl = authServiceUrl;
        //aca se podrían inyectar las urls de agregador, dinamicas y estaticas
    }

    public AuthResponseDTO login(String username, String password) {
        try {
            AuthResponseDTO authResponseDTO = webClient
                    .post()
                    .uri(authServiceUrl + "/auth")
                    .bodyValue(Map.of(
                            "username", username,
                            "password", password
                    ))
                    .retrieve()
                    .bodyToMono(AuthResponseDTO.class)
                    .block();
            return authResponseDTO;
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

    public RolesDTO getRoles(String accessToken) {
        try {
            RolesDTO response = webApiCallerService.getWithAuth(
                    authServiceUrl + "/auth/user/roles",
                    accessToken,
                    RolesDTO.class
            );
            return response;
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new RuntimeException("Error al obtener roles y permisos: " + e.getMessage(), e);
        }
    }

}