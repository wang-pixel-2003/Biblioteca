package com.biblioteca.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Clase de configuración de seguridad para la aplicación.
 *
 * Define las reglas de autorización, autenticación y manejo de contraseñas
 * utilizando Spring Security.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Configura el filtro de seguridad principal de la aplicación.
     *
     * - Deshabilita CSRF (Cross-Site Request Forgery).
     * - Define reglas de autorización para distintos endpoints:
     *   - Permite acceso público al registro de usuarios.
     *   - Requiere autenticación para consultas GET en "/api/v1/**".
     *   - Restringe operaciones de creación, actualización y modificación
     *     (POST, PUT, PATCH) a usuarios con rol ADMIN.
     *   - Cualquier otra petición requiere autenticación.
     * - Habilita autenticación básica HTTP.
     *
     * @param http Objeto de configuración de seguridad HTTP.
     * @return El filtro de seguridad configurado.
     * @throws Exception En caso de error en la configuración.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/auth/registro").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/v1/libros/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/api/v1/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    /**
     * Define el codificador de contraseñas utilizado en la aplicación.
     *
     * Actualmente se usa {@link NoOpPasswordEncoder}, que no encripta las contraseñas.
     * <b>Nota importante:</b> Esto no es seguro para producción. Se recomienda
     * utilizar un codificador como {@link org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder}.
     *
     * @return Instancia de {@link PasswordEncoder}.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}