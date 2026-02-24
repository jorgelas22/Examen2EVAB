package es.iesquevedo.interfaces;

import es.iesquevedo.modelo.Prestamo;
import java.util.List;
import java.util.Optional;

public interface IPrestamoRepository {
    boolean create(Prestamo prestamo);
    boolean deleteById(String id);
    List<Prestamo> findAll();
    Optional<Prestamo> findById(String id);
}