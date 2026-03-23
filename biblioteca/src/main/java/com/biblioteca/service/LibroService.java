package com.biblioteca.service;

import com.biblioteca.model.Categoria;
import com.biblioteca.model.Libro;
import com.biblioteca.repository.LibroRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Servicio encargado de gestionar la lógica de negocio relacionada con los libros.
 *
 * Proporciona métodos para listar, buscar, crear, actualizar y modificar el stock
 * de los libros en la biblioteca.
 */
@Service
public class LibroService {

    private final LibroRepository libroRepository;

    /**
     * Constructor que inyecta el repositorio de libros.
     *
     * @param libroRepository Repositorio para acceder a los datos de los libros.
     */
    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    /**
     * Obtiene la lista completa de libros registrados en el sistema.
     *
     * @return Lista de objetos {@link Libro}.
     */
    public List<Libro> listarTodos() {
        return libroRepository.findAll();
    }

    /**
     * Obtiene un libro específico a partir de su identificador único.
     *
     * @param id Identificador del libro.
     * @return El objeto {@link Libro} encontrado.
     * @throws IllegalArgumentException Si no se encuentra el libro.
     */
    public Libro obtenerPorId(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado"));
    }

    /**
     * Busca libros que pertenezcan a una categoría específica.
     *
     * @param categoria Categoría del libro.
     * @return Lista de libros que pertenecen a la categoría indicada.
     */
    public List<Libro> buscarPorCategoria(Categoria categoria) {
        return libroRepository.findByCategoria(categoria);
    }

    /**
     * Busca libros cuyo título contenga el texto especificado,
     * ignorando mayúsculas y minúsculas.
     *
     * @param titulo Fragmento del título a buscar.
     * @return Lista de libros que coinciden con el criterio.
     */
    public List<Libro> buscarPorTitulo(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo);
    }

    /**
     * Crea un nuevo libro en el sistema.
     *
     * @param libro Objeto {@link Libro} con los datos del nuevo libro.
     * @return El libro creado y persistido en la base de datos.
     */
    public Libro crearLibro(Libro libro) {
        return libroRepository.save(libro);
    }

    /**
     * Actualiza la información de un libro existente.
     *
     * @param id              Identificador del libro a actualizar.
     * @param libroActualizado Objeto {@link Libro} con los nuevos datos.
     * @return El libro actualizado y persistido en la base de datos.
     * @throws IllegalArgumentException Si el libro no existe.
     */
    public Libro actualizarLibro(Long id, Libro libroActualizado) {
        Libro libro = obtenerPorId(id);
        libro.setTitulo(libroActualizado.getTitulo());
        libro.setAutor(libroActualizado.getAutor());
        libro.setIsbn(libroActualizado.getIsbn());
        libro.setCantidadDisponible(libroActualizado.getCantidadDisponible());
        libro.setCategoria(libroActualizado.getCategoria());
        return libroRepository.save(libro);
    }

    /**
     * Actualiza únicamente la cantidad disponible (stock) de un libro.
     *
     * @param id            Identificador del libro.
     * @param nuevaCantidad Nueva cantidad de stock disponible.
     * @return El libro actualizado con la nueva cantidad.
     * @throws IllegalArgumentException Si el libro no existe.
     */
    public Libro actualizarStock(Long id, Integer nuevaCantidad) {
        Libro libro = obtenerPorId(id);
        libro.setCantidadDisponible(nuevaCantidad);
        return libroRepository.save(libro);
    }
}