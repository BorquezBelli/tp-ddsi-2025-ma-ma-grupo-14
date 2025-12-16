package ar.utn.ba.usuarios.controllers;

import ar.utn.ba.usuarios.dto.*;
import ar.utn.ba.usuarios.exceptions.DuplicateUsernameException;
import ar.utn.ba.usuarios.exceptions.InvalidTokenTypeException;
import ar.utn.ba.usuarios.exceptions.NotFoundException;

import ar.utn.ba.usuarios.exceptions.TokenConDatosInconsistentesException;
import ar.utn.ba.usuarios.models.entities.Rol;
import ar.utn.ba.usuarios.services.UsuariosService;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    private final UsuariosService usuariosService;

    @PostMapping
    public ResponseEntity<LogInResponse> logIn(@RequestBody LogInRequest loginRequest) {
        try {

            // Autenticar usuario usando el LoginService
            LogInResponse response = usuariosService.autenticarUsuario(loginRequest);

            log.info("El usuario {} está logueado. El token generado es {}", loginRequest.getUsername(), response.getAccessToken());

            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            log.info("El usuario {} no fue encontrado", loginRequest.getUsername());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

     @GetMapping("/{id}")
     public ResponseEntity<String> findUsuarioById(@PathVariable Long id){
        try{
            String respuesta = usuariosService.findUsuarioById(id);
            return ResponseEntity.ok(respuesta);
        } catch (NotFoundException e) {
            log.info("El usuario de id {} no fue encontrado", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
     }

    @PostMapping("/sign-up")
    public ResponseEntity<SignUpResponse> signUp(@RequestBody SignUpRequest signUpRequest) {
        try {

            SignUpResponse response = usuariosService.registrarUsuario(signUpRequest, List.of(Rol.CONTRIBUYENTE));

            log.info("El usuario {} se registró como {}", signUpRequest.getUsername(), signUpRequest.getName());

            return ResponseEntity.ok(response);

        } catch (DuplicateUsernameException e) {
            log.info("El usuario {} ya existe", signUpRequest.getUsername());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }


    @PostMapping("/refresh")
    public ResponseEntity<RefreshResponse> refreshToken(@RequestBody RefreshRequest refreshRequest) {
        try {

            RefreshResponse response = usuariosService.refresh(refreshRequest);

            log.info("Nuevo access token generado: {}", response.getAccessToken());

            return ResponseEntity.ok(response);
        }  catch (InvalidTokenTypeException e) {
            log.info("El Refresh Token enviado no es de tipo refresh");
            return ResponseEntity.badRequest().build();
        }  catch (TokenConDatosInconsistentesException e) {
            log.info("El Refresh Token enviado es inconsistente");
            return ResponseEntity.badRequest().build();
        }   catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }




    //NO HACE FALTA ENDPOINT para que nos pidan los roles y permisos, porque ya los metemos en el token
}
