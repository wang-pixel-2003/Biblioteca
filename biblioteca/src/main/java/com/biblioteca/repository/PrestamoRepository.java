package com.biblioteca.repository;

import com.biblioteca.model.EstadoPrestamo;
import com.biblioteca.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * Repositorio de acceso a datos para la entidad {@link Prestamo}.
 *
 * Extiende {@link JpaRepository} para proporcionar operaciones CRUD
 * y define consultas personalizadas relacionadas con los préstamos.
 */
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {

    /**
     * Busca préstamos activos o en un estado específico asociados
     * a un usuario identificado por su número de cédula.
     *
     * @param cedula Número de cédula del usuario.
     * @param estado Estado del préstamo (ej. ACTIVO, DEVUELTO).
     * @return Lista de préstamos que cumplen con los criterios.
     */
    List<Prestamo> findByUsuarioCedulaAndEstado(String cedula, EstadoPrestamo estado);

    /**
     * Busca préstamos activos o en un estado específico asociados
     * a un libro identificado por su ID.
     *
     * @param libroId Identificador del libro.
     * @param estado  Estado del préstamo (ej. ACTIVO, DEVUELTO).
     * @return Lista de préstamos que cumplen con los criterios.
     */
    List<Prestamo> findByLibroIdAndEstado(Long libroId, EstadoPrestamo estado);

    /**
     * Cuenta la cantidad de préstamos en un estado específico
     * asociados a un usuario identificado por su ID.
     *
     * @param usuarioId Identificador del usuario.
     * @param activo    Estado del préstamo (ej. ACTIVO).
     * @return Número de préstamos que cumplen con los criterios.
     */
    long countByUsuarioIdAndEstado(Long usuarioId, EstadoPrestamo activo);
}