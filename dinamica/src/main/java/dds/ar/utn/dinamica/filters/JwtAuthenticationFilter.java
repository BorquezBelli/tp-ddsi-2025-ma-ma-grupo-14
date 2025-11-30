package dds.ar.utn.dinamica.filters;

import dds.ar.utn.dinamica.models.entities.Rol;
import dds.ar.utn.dinamica.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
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
            // Soporte token DEV
            if ("dev-access-token-123".equals(token)) {
                var authorities = new ArrayList<SimpleGrantedAuthority>();
                authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
                authorities.add(new SimpleGrantedAuthority("ROLE_DEVELOPER")); // opcional

                var auth = new UsernamePasswordAuthenticationToken(
                        "developer",
                        null,
                        authorities
                );
                SecurityContextHolder.getContext().setAuthentication(auth);
                filterChain.doFilter(request, response);
                return;
            }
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
        String ctx = request.getContextPath();
        String relative = (ctx != null && !ctx.isEmpty() && path.startsWith(ctx)) ? path.substring(ctx.length()) : path;
        // No aplicar el filtro JWT a los endpoints públicos
        return "/api/hechos/crear".equals(relative) || "/api/hechos/crear/".equals(relative);
    }
}
