package ar.utn.ba.vistas.config;

import ar.utn.ba.vistas.controllers.auxiliares.DevUserFilter;
import ar.utn.ba.vistas.providers.CustomAuthProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.HiddenHttpMethodFilter;

/*
@EnableMethodSecurity(prePostEnabled = true)
@Configuration
public class SecurityConfig {

    @Bean
    public AuthenticationManager authManager(HttpSecurity http, CustomAuthProvider provider) throws Exception {
        return http.getSharedObject(AuthenticationManagerBuilder.class)
                .authenticationProvider(provider)
                .build();
    }

    @Bean
    public HiddenHttpMethodFilter hiddenHttpMethodFilter() {
        return new HiddenHttpMethodFilter();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Recursos estáticos y login público
                        .requestMatchers(
                                "/",
                                "/home",
                                "/informacion-legal",
                                "/importar-hechos",
                                "/crear-cuenta",
                                "/iniciar-sesion",
                                "/mapa",
                                "/hechos/**",
                                "/georef/**",
                                "/colecciones/**",
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/sign-up",
                                "/multimedia/**",
                                "/estadisticas/**"
                        ).permitAll()
                        // Ejemplo: Acceso a alumnos: ADMIN y DOCENTE
                        //.requestMatchers("/alumnos/**").hasAnyRole("ADMIN", "DOCENTE")
                        // Lo demás requiere autenticación
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/iniciar-sesion")    // tu template de login
                        .permitAll()
                        .defaultSuccessUrl("/home", true) // redirigir tras login exitoso
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/iniciar-sesion?logout") // redirigir tras logout
                        .permitAll()
                )
                .exceptionHandling(ex -> ex
                        // Usuario no autenticado → redirigir a login
                        .authenticationEntryPoint((request, response, authException) ->
                                response.sendRedirect("/iniciar-sesion?unauthorized")
                        )
                        // Usuario autenticado pero sin permisos → redirigir a página de error
                        .accessDeniedHandler((request, response, accessDeniedException) ->
                                response.sendRedirect("/403")
                        )
                );

        return http.build();
    }
}*/

@EnableMethodSecurity(prePostEnabled = true)
@Configuration
public class SecurityConfig {

    private final DevUserFilter devUserFilter;

    public SecurityConfig(DevUserFilter devUserFilter) {
        this.devUserFilter = devUserFilter;
    }


    @Bean
    public HiddenHttpMethodFilter hiddenHttpMethodFilter() {
        return new HiddenHttpMethodFilter();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                .addFilterBefore(devUserFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}