package es.iesquevedo.interfaces;

import es.iesquevedo.modelo.Socio;
import java.util.List;
import java.util.Optional;

public interface ISocioRepository {
    boolean create(Socio socio);
    boolean deleteById(String id);
    List<Socio> findAll();
    Optional<Socio> findById(String id);
}