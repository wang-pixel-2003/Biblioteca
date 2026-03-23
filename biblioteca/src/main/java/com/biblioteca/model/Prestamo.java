package com.biblioteca.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

/**
 * Entidad que representa un préstamo de un libro dentro del sistema de biblioteca.
 *
 * Cada préstamo está asociado a un usuario y a un libro, e incluye información
 * sobre las fechas de préstamo y devolución, así como el estado actual del préstamo.
 */
@Entity
@Data
public class Prestamo {

    /**
     * Identificador único del préstamo (clave primaria).
     * Se genera automáticamente con estrategia de identidad.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Fecha en la que se realizó el préstamo.
     */
    private LocalDate fechaPrestamo;

    /**
     * Fecha en la que se devolvió el libro.
     * Puede ser nula si el préstamo aún está activo.
     */
    private LocalDate fechaDevolucion;

    /**
     * Estado actual del préstamo (ej. ACTIVO, DEVUELTO).
     * Representado como un valor enumerado.
     */
    @Enumerated(EnumType.STRING)
    private EstadoPrestamo estado;

    /**
     * Usuario asociado al préstamo.
     * Relación muchos a uno: un usuario puede tener varios préstamos.
     */
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    /**
     * Libro asociado al préstamo.
     * Relación muchos a uno: un libro puede estar en varios préstamos.
     */
    @ManyToOne
    @JoinColumn(name = "libro_id")
    private Libro libro;
}