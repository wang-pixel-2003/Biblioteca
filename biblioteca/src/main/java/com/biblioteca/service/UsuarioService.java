package com.biblioteca.service;

import com.biblioteca.model.Rol;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

/**
 * Servicio encargado de gestionar la lógica de negocio relacionada con los usuarios.
 *
 * Proporciona métodos para buscar usuarios por cédula y registrar nuevos usuarios,
 * asegurando reglas de negocio como la unicidad de la cédula y asignación de rol por defecto.
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    /**
     * Constructor que inyecta el repositorio de usuarios.
     *
     * @param usuarioRepository Repositorio para acceder a los datos de usuarios.
     */
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Busca un usuario por su número de cédula.
     *
     * @param cedula Número de cédula único del usuario.
     * @return Un {@link Optional} que contiene el usuario si existe,
     *         o vacío si no se encuentra.
     */
    public Optional<Usuario> buscarPorCedula(String cedula) {
        return usuarioRepository.findByCedula(cedula);
    }

    /**
     * Registra un nuevo usuario en el sistema.
     *
     * Reglas de negocio:
     * - La cédula debe ser única (no puede existir otro usuario con la misma).
     * - Se asigna el rol por defecto {@link Rol#USER}.
     *
     * @param usuario Objeto {@link Usuario} con los datos del nuevo usuario.
     * @return El usuario registrado y persistido en la base de datos.
     * @throws IllegalArgumentException Si ya existe un usuario con la misma cédula.
     */
    public Usuario registrarUsuario(Usuario usuario) {
        // Validar que no exista otro con la misma cédula
        if (usuarioRepository.findByCedula(usuario.getCedula()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un usuario con esa cédula");
        }
        usuario.setRol(Rol.USER); // rol por defecto
        return usuarioRepository.save(usuario);
    }
}