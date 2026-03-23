package com.biblioteca.repository;

import com.biblioteca.model.Categoria;
import com.biblioteca.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * Repositorio de acceso a datos para la entidad {@link Libro}.
 *
 * Extiende {@link JpaRepository} para proporcionar operaciones CRUD
 * y define consultas personalizadas relacionadas con los libros.
 */
public interface LibroRepository extends JpaRepository<Libro, Long> {

    /**
     * Busca todos los libros que pertenezcan a una categoría específica.
     *
     * @param categoria Categoría del libro.
     * @return Lista de libros que pertenecen a la categoría indicada.
     */
    List<Libro> findByCategoria(Categoria categoria);

    /**
     * Busca libros cuyo título contenga el texto especificado,
     * ignorando mayúsculas y minúsculas.
     *
     * @param titulo Fragmento del título a buscar.
     * @return Lista de libros cuyo título coincide parcial o totalmente.
     */
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
}