package com.biblioteca.config;

import com.biblioteca.model.Rol;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Clase de configuración que inicializa datos en la base de datos
 * al arrancar la aplicación.
 *
 * Se asegura de que exista un usuario administrador por defecto.
 */
@Configuration
public class DataInitializer {

    /**
     * Método que define un {@link CommandLineRunner} como un bean de Spring.
     *
     * Este runner se ejecuta al iniciar la aplicación y verifica si existe
     * un usuario administrador con una cédula específica. En caso de que no exista,
     * se crea y se guarda en la base de datos.
     *
     * @param usuarioRepository Repositorio para acceder y manipular datos de usuarios.
     * @return Un {@link CommandLineRunner} que inicializa el usuario administrador.
     */
    @Bean
    CommandLineRunner initDatabase(UsuarioRepository usuarioRepository) {
        return args -> {
            // Verifica si ya existe un usuario con la cédula "0000000000"
            if (usuarioRepository.findByCedula("0000000000").isEmpty()) {
                // Crea un nuevo usuario administrador
                Usuario admin = new Usuario();
                admin.setNombre("Administrador");
                admin.setCedula("0000000000");
                admin.setEmail("admin@biblioteca.com");
                admin.setPassword("admin123"); // Contraseña en texto plano (no recomendado en producción)
                admin.setRol(Rol.ADMIN);

                // Guarda el usuario en la base de datos
                usuarioRepository.save(admin);
            }
        };
    }
}