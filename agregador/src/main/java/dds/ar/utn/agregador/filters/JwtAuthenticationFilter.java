package dds.ar.utn.agregador.filters;

import dds.ar.utn.agregador.utils.JwtUtil;
import dds.ar.utn.agregador.utils.Rol;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class JwtAuthenticationFilter extends OncePerRequestFilter {

    /*
    --  ACLARACIÓN ---

    En realidad, en este servicio, esta clase no tiene mucho sentido, ya que todas las rutas expuestas son PUBLICAS

    Lo pongo acá porque es la lógica comun entre todos los servicios, AGREGADOR, DINAMICAS, ESTATICAS

    Cada servicio debe seleccionar las rutas que quiere proteger, SpringBoot llama automaticamente a esta clase

    */


    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            try {

                String username = JwtUtil.validarToken(token);

                List<SimpleGrantedAuthority> authorities = new ArrayList<>();

                authorities.add(new SimpleGrantedAuthority("ROLE_USER"));

                Claims claims = JwtUtil.obtenerClaims(token);

                List<Rol> roles = JwtUtil.obtenerRoles(claims);

                roles.forEach(role -> {
                    authorities.add(new SimpleGrantedAuthority( "ROLE_" + role.name() ));
                });

                var auth = new UsernamePasswordAuthenticationToken(
                        username,
                        null,
                        authorities// agregar los roles recuperandolos del token
                );

                SecurityContextHolder.getContext().setAuthentication(auth);
            } catch (Exception e) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token inválido");
                return;
            }
        } else {
            System.out.println("No hay token de autorización");
        }

        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();

        AntPathMatcher matcher = new AntPathMatcher();

        return matcher.match( "/api/auth", path) ||
                matcher.match("/api/auth/refresh", path) ||
                matcher.match("/api/auth/sign-up", path) ||
                matcher.match("/api/hechos/**", path) ||
                matcher.match("/api/colecciones", path) ||
                matcher.match("/api/colecciones/*/hechos", path) ||      // {id} se convierte en *
                matcher.match("/api/categorias", path) ||
                matcher.match("/api/origenes", path) ||
                matcher.match("/api/fuentes", path) ||
                matcher.match("/api/metamapa/**", path);
    }
}
