package com.biblioteca.controller;

import com.biblioteca.model.Prestamo;
import com.biblioteca.service.PrestamoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST encargado de gestionar las operaciones relacionadas
 * con los préstamos de libros en la biblioteca.
 *
 * Expone endpoints bajo la ruta "/prestamos" para registrar, consultar
 * y devolver préstamos.
 */
@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    /**
     * Constructor que inyecta el servicio de préstamos.
     *
     * @param prestamoService Servicio que contiene la lógica de negocio
     *                        relacionada con los préstamos de libros.
     */
    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    /**
     * Obtiene la lista de préstamos activos asociados a un usuario específico.
     *
     * @param cedula Número de cédula del usuario.
     * @return Una lista de objetos {@link Prestamo} correspondientes al usuario.
     */
    @GetMapping("/usuario/{cedula}")
    public List<Prestamo> prestamosPorUsuario(@PathVariable String cedula) {
        return prestamoService.prestamosActivosPorUsuario(cedula);
    }

    /**
     * Registra un nuevo préstamo de un libro para un usuario.
     *
     * @param cedula  Número de cédula del usuario que solicita el préstamo.
     * @param libroId Identificador del libro a prestar.
     * @return Una respuesta HTTP:
     *         - 200 OK con el préstamo registrado si el proceso es exitoso.
     *         - 404 Not Found si el usuario o el libro no existen.
     *         - 400 Bad Request si el préstamo no puede realizarse (ej. stock insuficiente).
     */
    @PostMapping("/")
    public ResponseEntity<?> registrarPrestamo(@RequestParam String cedula, @RequestParam Long libroId) {
        try {
            Prestamo prestamo = prestamoService.registrarPrestamo(cedula, libroId);
            return ResponseEntity.ok(prestamo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404).body(e.getMessage()); // Not Found
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage()); // Bad Request
        }
    }

    /**
     * Marca un préstamo como devuelto.
     *
     * @param id Identificador del préstamo a devolver.
     * @return Una respuesta HTTP:
     *         - 200 OK con el préstamo actualizado si el proceso es exitoso.
     *         - 404 Not Found si el préstamo no existe.
     *         - 400 Bad Request si el préstamo no puede devolverse (ej. ya devuelto).
     */
    @PatchMapping("/{id}/devolver")
    public ResponseEntity<?> devolverPrestamo(@PathVariable Long id) {
        try {
            Prestamo prestamo = prestamoService.devolverPrestamo(id);
            return ResponseEntity.ok(prestamo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}