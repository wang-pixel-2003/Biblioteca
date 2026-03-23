package com.biblioteca.security;

import com.biblioteca.model.Usuario;
import com.biblioteca.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Implementación personalizada de {@link UserDetailsService} para la seguridad de la aplicación.
 *
 * Esta clase se encarga de cargar los detalles de un usuario desde la base de datos
 * utilizando su número de cédula como identificador. Los datos obtenidos se transforman
 * en un objeto {@link UserDetails} compatible con Spring Security.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    /**
     * Constructor que inyecta el repositorio de usuarios.
     *
     * @param usuarioRepository Repositorio para acceder a los datos de usuarios.
     */
    public CustomUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Carga un usuario por su número de cédula.
     *
     * Este método busca al usuario en la base de datos y, si lo encuentra,
     * construye un objeto {@link UserDetails} con sus credenciales y rol.
     *
     * @param cedula Número de cédula del usuario.
     * @return Un objeto {@link UserDetails} con la información del usuario.
     * @throws UsernameNotFoundException Si no se encuentra un usuario con la cédula indicada.
     */
    @Override
    public UserDetails loadUserByUsername(String cedula) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByCedula(cedula)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con cédula: " + cedula));

        return org.springframework.security.core.userdetails.User
                .withUsername(usuario.getCedula())
                .password(usuario.getPassword())
                .roles(usuario.getRol().name())
                .build();
    }
}