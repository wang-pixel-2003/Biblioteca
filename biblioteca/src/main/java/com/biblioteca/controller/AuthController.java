package com.biblioteca.controller;

import com.biblioteca.model.Usuario;
import com.biblioteca.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST encargado de manejar las operaciones de autenticación
 * y registro de usuarios en el sistema.
 *
 * Expone endpoints bajo la ruta "/auth".
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioService usuarioService;

    /**
     * Constructor que inyecta el servicio de usuarios.
     *
     * @param usuarioService Servicio que contiene la lógica de negocio
     *                       relacionada con los usuarios.
     */
    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Endpoint para registrar un nuevo usuario en el sistema.
     *
     * Recibe un objeto {@link Usuario} en el cuerpo de la petición y
     * delega la lógica de registro al {@link UsuarioService}.
     *
     * @param usuario Objeto con los datos del usuario a registrar.
     * @return Una respuesta HTTP:
     *         - 200 OK con el usuario registrado si el proceso es exitoso.
     *         - 409 Conflict si ocurre un error de validación (por ejemplo,
     *           usuario ya existente).
     */
    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody Usuario usuario) {
        try {
            Usuario nuevo = usuarioService.registrarUsuario(usuario);
            return ResponseEntity.ok(nuevo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(409).body(e.getMessage()); // Conflict
        }
    }
}