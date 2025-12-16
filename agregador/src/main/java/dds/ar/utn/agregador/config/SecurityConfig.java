package dds.ar.utn.agregador.config;

import dds.ar.utn.agregador.filters.JwtAuthenticationFilter;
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
                .authorizeHttpRequests(auth -> auth

                        // ====== RUTAS PÚBLICAS (NO PROTEGER) ======

                        // Auth
                        .requestMatchers("/api/auth", "/api/auth/refresh").permitAll()

                        // Hechos públicos
                        .requestMatchers(
                                "/api/hechos",
                                "/api/hechos/reducidos",
                                "/api/hechos/destacados",
                                "/api/hechos/{id}"
                        ).permitAll()

                        // Colecciones público
                        .requestMatchers(
                                "/api/colecciones",
                                "/api/colecciones/destacadas",
                                "/api/colecciones/{id}/hechos"
                        ).permitAll()

                        // Metamapa colecciones
                        .requestMatchers(
                                "/api/metamapa/colecciones",
                                "/api/metamapa/colecciones/{id}/hechos",
                                "/api/metamapa/colecciones/colecciones"
                        ).permitAll()

                        // Metamapa hechos
                        .requestMatchers(
                                "/api/metamapa/hechos",
                                "/api/metamapa/hechos/{id}",
                                "/api/metamapa/hechos/informar"
                        ).permitAll()

                        // Estadísticas
                        .requestMatchers(
                                "/api/estadisticas/hechos",
                                "/api/estadisticas/solicitudesDeEliminacion",
                                "/api/estadisticas/colecciones"
                        ).permitAll()

                        // Mock cronjobs

                        .requestMatchers(
                                "/api/mock_cronjobs/**"
                        ).permitAll()


                        // Recursos Front
                        .requestMatchers(
                                "/api/categorias",
                                "/api/fuentes",
                                "/api/origenes"
                        ).permitAll()

                        .requestMatchers(
                                "/api/solicitudesDeEliminacion" //si es post, no hay preauthorize-> permitido, para los que haya preauthorize o {id} ---> se requiere rol e inicio de sesión
                        ).permitAll()



                        // ====== CUALQUIER OTRA RUTA → protegida ======
                        .anyRequest().authenticated()
                )

                // Filtro JWT
                .addFilterBefore(new JwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}




