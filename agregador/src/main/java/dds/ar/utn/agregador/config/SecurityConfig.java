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
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers(
                            //"/api/**",                   //  ----> esto es para cuando querramos probar el agregador con postman, descomentarlo
                            "/api/auth",
                            "/api/auth/refresh",
                            "/api/hechos/**",
                            "/api/colecciones", // SOLO PONE COMO PÚBLICO LA EXPOSICION DE LAS COLECCIONES VACÍAS
                            "/api/colecciones/{id}/hechos", //NAVEGAR COLECCION ES PUBLICO
                            "/api/categorias",
                            "/api/origenes",
                            "/api/fuentes",
                            "/api/metamapa/**"
                            ).permitAll();

                    auth.anyRequest().authenticated();
                })
                .addFilterBefore(new JwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}




