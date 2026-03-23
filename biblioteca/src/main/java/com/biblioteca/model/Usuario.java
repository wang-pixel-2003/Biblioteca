package com.biblioteca.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

/**
 * Entidad que representa a un usuario dentro del sistema de biblioteca.
 *
 * Cada usuario tiene un nombre, cédula única, correo electrónico,
 * contraseña, rol dentro del sistema y una lista de préstamos asociados.
 */
@Entity
@Table(name = "usuarios", uniqueConstraints = {
        @UniqueConstraint(columnNames = "cedula")
})
@Data
public class Usuario {

    /**
     * Identificador único del usuario (clave primaria).
     * Se genera automáticamente con estrategia de identidad.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre completo del usuario.
     */
    private String nombre;

    /**
     * Número de cédula único que identifica al usuario.
     * No puede ser nulo y debe ser único en la base de datos.
     */
    @Column(nullable = false, unique = true)
    private String cedula;

    /**
     * Correo electrónico del usuario.
     */
    private String email;

    /**
     * Contraseña del usuario.
     * Nota: en producción debe almacenarse encriptada.
     */
    private String password;

    /**
     * Rol del usuario dentro del sistema (ej. ADMIN, CLIENTE).
     * Representado como un valor enumerado.
     */
    @Enumerated(EnumType.STRING)
    private Rol rol;

    /**
     * Lista de préstamos asociados al usuario.
     * Relación uno a muchos: un usuario puede tener varios préstamos.
     */
    @OneToMany(mappedBy = "usuario")
    private List<Prestamo> prestamos;
}