package dds.ar.utn.estatica.config;

import dds.ar.utn.estatica.filters.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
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
                .authorizeHttpRequests(auth -> { auth
                    // Ruta específica que requiere autenticación (y rol ADMIN vía @PreAuthorize)
                    .requestMatchers(HttpMethod.POST, "/api/hechos/subir-csv").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/hechos/prueba-token").authenticated()
                            // Todas las demás rutas bajo /api/hechos/** (y cualquier otra) son públicas
                    .anyRequest().permitAll();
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
