package es.iesquevedo.service;

import es.iesquevedo.interfaces.ILibroRepository;
import es.iesquevedo.modelo.Libro;

import java.util.List;
import java.util.Optional;

public class LibroService {
    private final ILibroRepository repo;

    // IoC: recibe repository por constructor
    public LibroService(ILibroRepository repo) {
        this.repo = repo;
    }

    public boolean altaLibro(Libro libro) {
        if (libro.getId() == null || libro.getId().isBlank()) return false;
        if (libro.getEditorial() == null || libro.getEditorial().isBlank()) return false;
        return repo.create(libro);
    }

    public boolean bajaLibro(String id) {
        return repo.deleteById(id);
    }

    public List<Libro> listar() {
        return repo.findAll();
    }

    public Optional<Libro> buscarPorId(String id) {
        return repo.findById(id);
    }

    public void actualizar(Libro libro) {
        repo.update(libro);
    }
}