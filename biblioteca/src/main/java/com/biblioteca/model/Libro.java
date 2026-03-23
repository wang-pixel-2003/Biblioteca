package com.biblioteca.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

/**
 * Entidad que representa un libro dentro del sistema de biblioteca.
 *
 * Cada libro tiene un título, autor, ISBN único, cantidad disponible,
 * categoría y una lista de préstamos asociados.
 */
@Entity
@Table(name = "libros", uniqueConstraints = {
        @UniqueConstraint(columnNames = "isbn")
})
@Data
public class Libro {

    /**
     * Identificador único del libro (clave primaria).
     * Se genera automáticamente con estrategia de identidad.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Título del libro.
     */
    private String titulo;

    /**
     * Autor del libro.
     */
    private String autor;

    /**
     * Código ISBN único que identifica al libro.
     */
    @Column(unique = true)
    private String isbn;

    /**
     * Cantidad de ejemplares disponibles en la biblioteca.
     */
    private Integer cantidadDisponible;

    /**
     * Categoría del libro, representada como un valor enumerado.
     */
    @Enumerated(EnumType.STRING)
    private Categoria categoria;

    /**
     * Lista de préstamos asociados a este libro.
     * Relación uno a muchos: un libro puede tener varios préstamos.
     */
    @OneToMany(mappedBy = "libro")
    private List<Prestamo> prestamos;
}