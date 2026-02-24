package es.iesquevedo.interfaces;

import es.iesquevedo.modelo.Libro;
import java.util.List;
import java.util.Optional;

public interface ILibroRepository {
    boolean create(Libro libro);
    boolean deleteById(String id);
    List<Libro> findAll();
    Optional<Libro> findById(String id);
    void update(Libro updated);
}