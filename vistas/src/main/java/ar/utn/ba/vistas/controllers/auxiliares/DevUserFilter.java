package ar.utn.ba.vistas.controllers.auxiliares;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class DevUserFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        if (SecurityContextHolder.getContext().getAuthentication() == null) {

            UserDetails mockUser = User.withUsername("developer")
                    .password("password123")
                    .authorities("ADMIN")
                    .roles("CONTRIBUYENTE")
                    .build();

            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(
                            mockUser,
                            null,
                            mockUser.getAuthorities()
                    );

            SecurityContextHolder.getContext().setAuthentication(auth);

            HttpSession session = request.getSession();

            if (session.getAttribute("accessToken") == null) {
                session.setAttribute("accessToken", "dev-access-token-123");
            }

            if (session.getAttribute("refreshToken") == null) {
                session.setAttribute("refreshToken", "dev-refresh-token-123");
            }

            // Asignar un id al usuario mockeado en la sesión
            if (session.getAttribute("userId") == null) {
                session.setAttribute("userId", 488L);
            }
        }

        filterChain.doFilter(request, response);
    }
}
