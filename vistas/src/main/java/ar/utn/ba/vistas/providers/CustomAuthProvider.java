package ar.utn.ba.vistas.providers;

import ar.utn.ba.vistas.dto.auth.LogInResponse;
import ar.utn.ba.vistas.dto.auth.Rol;
import ar.utn.ba.vistas.services.AuthenticationService;
import ar.utn.ba.vistas.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;

import java.util.ArrayList;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.List;

@Component
public class CustomAuthProvider implements AuthenticationProvider {

    private static final Logger log = LoggerFactory.getLogger(CustomAuthProvider.class);
    private final AuthenticationService externalAuthService;

    public CustomAuthProvider(AuthenticationService externalAuthService) {
        this.externalAuthService = externalAuthService;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {

        String username = authentication.getName(); // DATOS DEL FORMULARIO, no me importa como llegaron
        String password = authentication.getCredentials().toString(); //DATOS DEL FORMULARIO, no me importa como llegaron

        try {
            // Llamada a servicio externo para obtener tokens
            LogInResponse authResponse = externalAuthService.login(username, password);

            if (authResponse == null)
                throw new BadCredentialsException("Usuario o contraseña inválidos");


            log.info("Usuario logeado! Configurando variables de sesión");

            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
            HttpServletRequest request = attributes.getRequest();

            String accessToken = authResponse.getAccessToken();
            String refreshToken = authResponse.getRefreshToken();

            request.getSession().setAttribute("accessToken", accessToken);
            request.getSession().setAttribute("refreshToken", refreshToken);
            request.getSession().setAttribute("username", username);

            /*
            Acá tengo dos alternativas para obtener los roles y guardarlos en la sesión para sesgar botones

            1) Como ya tengo los roles en los claims del token, puedo leer los claims del token, pero para eso
            el FRONT tiene que tener la misma key y lógica para leer claims y tokens. Leve acoplamiento entre módulos de FRONT y AUTH.
            Igualmente el resto de los módulos iban a estar acoplados a este modulo.

            2) Puedo pedirle los roles en otra request al servicio de autenticación, así el FRONT no tiene ni idea de la clave
            */

            List<Rol> roles = new ArrayList<>();

            Claims claims = JwtUtil.obtenerClaims(refreshToken);

            roles = JwtUtil.obtenerRoles(claims);

            log.info("Cargando roles del usuario en sesión");
            request.getSession().setAttribute("roles", roles);

            // Guardar userId si existe en el token
            Number uid = claims.get("userId", Number.class);
            if (uid != null) {
                Long userId = uid.longValue();
                request.getSession().setAttribute("userId", userId);
                log.info("userId={} guardado en sesión", userId);
            } else {
                log.warn("Token sin userId en claims");
            }

            List<GrantedAuthority> authorities = new ArrayList<>();

            roles.forEach(rol -> {
               authorities.add(new SimpleGrantedAuthority("ROLE_" +rol.name()));
            });

            return new UsernamePasswordAuthenticationToken(username, password, authorities);

        } catch (RuntimeException e) {
            throw new BadCredentialsException("Error en el sistema de autenticación: " + e.getMessage());
        }
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.equals(UsernamePasswordAuthenticationToken.class);
    }
}
