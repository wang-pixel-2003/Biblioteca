package com.biblioteca.service;

import com.biblioteca.model.EstadoPrestamo;
import com.biblioteca.model.Libro;
import com.biblioteca.model.Prestamo;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.PrestamoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

/**
 * Servicio encargado de gestionar la lógica de negocio relacionada con los préstamos.
 *
 * Proporciona métodos para registrar, consultar y devolver préstamos,
 * asegurando las reglas de negocio como disponibilidad de libros y
 * límite de préstamos activos por usuario.
 */
@Service
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final UsuarioService usuarioService;
    private final LibroService libroService;

    /**
     * Constructor que inyecta los servicios y repositorios necesarios.
     *
     * @param prestamoRepository Repositorio de préstamos.
     * @param usuarioService     Servicio de usuarios.
     * @param libroService       Servicio de libros.
     */
    public PrestamoService(PrestamoRepository prestamoRepository,
                           UsuarioService usuarioService,
                           LibroService libroService) {
        this.prestamoRepository = prestamoRepository;
        this.usuarioService = usuarioService;
        this.libroService = libroService;
    }

    /**
     * Obtiene la lista de préstamos activos asociados a un usuario específico.
     *
     * @param cedula Número de cédula del usuario.
     * @return Lista de préstamos activos del usuario.
     */
    public List<Prestamo> prestamosActivosPorUsuario(String cedula) {
        return prestamoRepository.findByUsuarioCedulaAndEstado(cedula, EstadoPrestamo.ACTIVO);
    }

    /**
     * Registra un nuevo préstamo para un usuario y un libro.
     *
     * Reglas de negocio:
     * - El usuario debe existir.
     * - El libro debe tener ejemplares disponibles.
     * - El usuario no puede tener más de 3 préstamos activos.
     *
     * @param cedula  Número de cédula del usuario.
     * @param libroId Identificador del libro.
     * @return El préstamo registrado.
     * @throws IllegalArgumentException Si el usuario no existe.
     * @throws IllegalStateException    Si no hay ejemplares disponibles o el usuario ya tiene 3 préstamos activos.
     */
    public Prestamo registrarPrestamo(String cedula, Long libroId) {
        Usuario usuario = usuarioService.buscarPorCedula(cedula)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        Libro libro = libroService.obtenerPorId(libroId);
        if (libro.getCantidadDisponible() <= 0) {
            throw new IllegalStateException("No hay ejemplares disponibles");
        }

        if (prestamosActivosPorUsuario(cedula).size() >= 3) {
            throw new IllegalStateException("El usuario ya tiene 3 préstamos activos");
        }

        Prestamo prestamo = new Prestamo();
        prestamo.setUsuario(usuario);
        prestamo.setLibro(libro);
        prestamo.setFechaPrestamo(LocalDate.now());
        prestamo.setEstado(EstadoPrestamo.ACTIVO);

        libro.setCantidadDisponible(libro.getCantidadDisponible() - 1);
        libroService.actualizarStock(libro.getId(), libro.getCantidadDisponible());

        return prestamoRepository.save(prestamo);
    }

    /**
     * Marca un préstamo como devuelto y actualiza el stock del libro.
     *
     * @param id Identificador del préstamo.
     * @return El préstamo actualizado con estado DEVUELTO.
     * @throws IllegalArgumentException Si el préstamo no existe.
     * @throws IllegalStateException    Si el préstamo ya fue devuelto previamente.
     */
    public Prestamo devolverPrestamo(Long id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Préstamo no encontrado"));

        if (prestamo.getEstado() == EstadoPrestamo.DEVUELTO) {
            throw new IllegalStateException("El préstamo ya fue devuelto");
        }

        prestamo.setEstado(EstadoPrestamo.DEVUELTO);
        prestamo.setFechaDevolucion(LocalDate.now());

        Libro libro = prestamo.getLibro();
        libro.setCantidadDisponible(libro.getCantidadDisponible() + 1);
        libroService.actualizarStock(libro.getId(), libro.getCantidadDisponible());

        return prestamoRepository.save(prestamo);
    }
}