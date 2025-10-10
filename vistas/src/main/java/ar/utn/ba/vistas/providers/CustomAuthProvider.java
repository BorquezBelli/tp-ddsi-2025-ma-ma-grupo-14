package ar.utn.ba.vistas.providers;

import ar.utn.ba.vistas.dto.auth.AuthResponseDTO;
import ar.utn.ba.vistas.dto.auth.RolesDTO;
import ar.utn.ba.vistas.services.AuthenticationService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.ArrayList;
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

        String username = authentication.getName();
        String password = authentication.getCredentials().toString();

        try {
            // Llamada a servicio externo para obtener tokens
            AuthResponseDTO authResponse = externalAuthService.login(username, password);

            if (authResponse == null) {
                throw new BadCredentialsException("Usuario o contraseña inválidos");
            }

            log.info("Usuario logeado! Configurando variables de sesión");

            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
            HttpServletRequest request = attributes.getRequest();

            request.getSession().setAttribute("accessToken", authResponse.getAccessToken());
            request.getSession().setAttribute("refreshToken", authResponse.getRefreshToken());
            request.getSession().setAttribute("username", username);


            //log.info("Buscando roles del usuario");
            //RolesDTO roles = externalAuthService.getRoles(authResponse.getAccessToken());
            // todo obtener roles de los claims

            log.info("Cargando roles del usuario en sesión");

           // request.getSession().setAttribute("roles", roles.getRoles());
            //todo descomentar cuando este el todo de la linea 59
            // podría no meter los roles tambien en la sesion, pero para para no modificar tanto codigo
            // de ezequiel los dejo ahi y listo, sabemos que también los tenemos en el token

            List<GrantedAuthority> authorities = new ArrayList<>();

            //roles.getRoles().forEach(rol -> {
            //    authorities.add(new SimpleGrantedAuthority("ROLE_" +rol.name()));
            //});
            //todo descomentar cuando este el todo de la linea 59
            // podría no meter los roles tambien en la sesion, pero para para no modificar tanto codigo
            // de ezequiel los dejo ahi y listo, sabemos que también los tenemos en el token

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
