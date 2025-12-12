package dds.ar.utn.dinamica.config;

import dds.ar.utn.dinamica.filters.JwtAuthenticationFilter;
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
                    // ===================================================================
                    // RUTAS PÚBLICAS (sin @PreAuthorize en el controller)
                    // ===================================================================
                .requestMatchers(HttpMethod.GET, "/api/hechos").permitAll()                          // findAllAgregador
                            .requestMatchers(HttpMethod.GET, "/api/hechos/actualizables").permitAll()           // findAllAgregadorModificados
                            .requestMatchers(HttpMethod.DELETE, "/api/hechos/{id}").permitAll()                 // softDelete
                            .requestMatchers(HttpMethod.POST, "/api/hechos/consenso").permitAll()               // estaConsensuado
                            .requestMatchers(HttpMethod.GET, "/api/hechos/{id}").permitAll()                     // findByIdAgregador
                            .requestMatchers(HttpMethod.POST, "/api/hechos/contribuyente/crear").permitAll()    // create (ya lo tenías)

                            // ===================================================================
                            // RUTAS QUE REQUIEREN AUTENTICACIÓN (tienen @PreAuthorize)
                            // ===================================================================
                            .requestMatchers(HttpMethod.GET, "/api/hechos/admin").authenticated()               // findAllAdmin (ADMIN)
                            .requestMatchers(HttpMethod.GET, "/api/hechos/admin/{id}").authenticated()          // findByIdAdmin (ADMIN)
                            .requestMatchers(HttpMethod.PATCH, "/api/hechos/contribuyente/modificar/{id}").authenticated()  // solicitarModificacion (CONTRIBUYENTE)
                            .requestMatchers(HttpMethod.GET, "/api/hechos/admin/solicitudesDeEdicion").authenticated()       // findAllSolicitudesEdicion (ADMIN)
                            .requestMatchers(HttpMethod.GET, "/api/hechos/admin/solicitudesDeEdicion/{id}").authenticated() // verSolicitud (ADMIN)
                            .requestMatchers(HttpMethod.PATCH, "/api/hechos/admin/solicitudesDeEdicion/{id}").authenticated() // update (ADMIN)
                            .requestMatchers(HttpMethod.GET, "/api/hechos/contribuyente/{id}").authenticated()  // findAllByContribuyenteId (CONTRIBUYENTE)
                            .requestMatchers(HttpMethod.GET, "/api/hechos/{id}").authenticated()
                        // ===================================================================
                            // Cualquier otra ruta bajo /api/hechos/** que no hayamos listado → denegar por seguridad
                            // ===================================================================
                            .requestMatchers("/api/hechos/**").denyAll();

                    // Si tienes otras rutas fuera de /api/hechos (health, actuator, etc.) puedes agregarlas aquí
                    // .anyRequest().permitAll()
                })
                .addFilterBefore(new JwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);


        return http.build();
    }
}
