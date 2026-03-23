package com.biblioteca.controller;

import com.biblioteca.model.Libro;
import com.biblioteca.service.LibroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST encargado de gestionar las operaciones relacionadas
 * con los libros en la biblioteca.
 *
 * Expone endpoints bajo la ruta "/libros" para realizar operaciones CRUD
 * y búsquedas específicas.
 */
@RestController
@RequestMapping("/libros")
public class LibroController {

    private final LibroService libroService;

    /**
     * Constructor que inyecta el servicio de libros.
     *
     * @param libroService Servicio que contiene la lógica de negocio
     *                     relacionada con los libros.
     */
    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    /**
     * Obtiene la lista completa de libros registrados en el sistema.
     *
     * @return Una lista de objetos {@link Libro}.
     */
    @GetMapping("/")
    public List<Libro> listarTodos() {
        return libroService.listarTodos();
    }

    /**
     * Obtiene un libro específico a partir de su identificador único.
     *
     * @param id Identificador del libro.
     * @return Una respuesta HTTP con el objeto {@link Libro} encontrado.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.obtenerPorId(id));
    }

    /**
     * Busca libros cuyo título coincida (total o parcialmente) con el parámetro dado.
     *
     * @param titulo Título o fragmento del título a buscar.
     * @return Una lista de objetos {@link Libro} que cumplen con el criterio.
     */
    @GetMapping("/buscar")
    public List<Libro> buscarPorTitulo(@RequestParam String titulo) {
        return libroService.buscarPorTitulo(titulo);
    }

    /**
     * Crea un nuevo libro en el sistema.
     *
     * @param libro Objeto {@link Libro} con los datos del nuevo libro.
     * @return Una respuesta HTTP con el libro creado.
     */
    @PostMapping("/")
    public ResponseEntity<Libro> crear(@RequestBody Libro libro) {
        return ResponseEntity.ok(libroService.crearLibro(libro));
    }

    /**
     * Actualiza la información de un libro existente.
     *
     * @param id    Identificador del libro a actualizar.
     * @param libro Objeto {@link Libro} con los nuevos datos.
     * @return Una respuesta HTTP con el libro actualizado.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id, @RequestBody Libro libro) {
        return ResponseEntity.ok(libroService.actualizarLibro(id, libro));
    }

    /**
     * Actualiza únicamente el stock disponible de un libro.
     *
     * @param id       Identificador del libro.
     * @param cantidad Nueva cantidad de stock.
     * @return Una respuesta HTTP con el libro actualizado.
     */
    @PatchMapping("/{id}/stock")
    public ResponseEntity<Libro> actualizarStock(@PathVariable Long id, @RequestParam Integer cantidad) {
        return ResponseEntity.ok(libroService.actualizarStock(id, cantidad));
    }
}