package com.biblioteca.repository;

import com.biblioteca.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Repositorio de acceso a datos para la entidad {@link Usuario}.
 *
 * Extiende {@link JpaRepository} para proporcionar operaciones CRUD
 * y define consultas personalizadas relacionadas con los usuarios.
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por su número de cédula.
     *
     * @param cedula Número de cédula único del usuario.
     * @return Un {@link Optional} que contiene el usuario si existe,
     *         o vacío si no se encuentra.
     */
    Optional<Usuario> findByCedula(String cedula);
}