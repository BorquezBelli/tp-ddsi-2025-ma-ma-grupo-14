package ar.utn.ba.usuarios.config;

import ar.utn.ba.usuarios.filters.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        System.out.println("=== CONFIGURANDO SECURITY ===");

        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers("/api/auth", "/api/auth/{id}", "/api/auth/refresh","/api/auth/sign-up").permitAll();// estoy protegiendo todoo
                    auth.anyRequest().authenticated();
                })
                .addFilterBefore(new JwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);

                /*
                en realidad, en este servicio, no hay otras posibles peticiones
                además de hacer LOG IN, REFRESCAR TOKEN y REGISTRARSE
                y todas estas rutas serán PUBLICAS
                ¿por qué pongo la linea de "addFilterBefore"?
                porque es lo que deberían replicar AGREGADOR, DINAMICAS, ESTATICAS, etc.
                */

        return http.build();
    }
}
