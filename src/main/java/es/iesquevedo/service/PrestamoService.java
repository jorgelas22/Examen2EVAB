package es.iesquevedo.service;

import es.iesquevedo.interfaces.ILibroRepository;
import es.iesquevedo.interfaces.IPrestamoRepository;
import es.iesquevedo.interfaces.ISocioRepository;
import es.iesquevedo.modelo.Libro;
import es.iesquevedo.modelo.Prestamo;
import es.iesquevedo.modelo.Socio;

import java.util.List;
import java.util.Optional;

public class PrestamoService {
    private final IPrestamoRepository prestamoRepo;
    private final ILibroRepository libroRepo;
    private final ISocioRepository socioRepo;

    // IoC: recibe los 3 repositories por constructor
    public PrestamoService(IPrestamoRepository prestamoRepo, ILibroRepository libroRepo, ISocioRepository socioRepo) {
        this.prestamoRepo = prestamoRepo;
        this.libroRepo = libroRepo;
        this.socioRepo = socioRepo;
    }

    public boolean crearPrestamo(Prestamo a) {
        if (a.getId() == null || a.getId().isBlank()) return false;
        Optional<Libro> libro = libroRepo.findById(a.getLibroId());
        if (libro.isEmpty()) return false;
        if (!libro.get().isDisponible()) return false;
        Optional<Socio> socio = socioRepo.findById(a.getSocioId());
        if (socio.isEmpty()) return false;
        // marcar libro no disponible
        Libro c = libro.get();
        c.setDisponible(false);
        libroRepo.update(c);
        return prestamoRepo.create(a);
    }

    public boolean finalizarPrestamo(String id) {
        Optional<Prestamo> a = prestamoRepo.findById(id);
        if (a.isEmpty()) return false;
        // marcar libro disponible
        prestamoRepo.deleteById(id);
        Optional<Libro> c = libroRepo.findById(a.get().getLibroId());
        c.ifPresent(co -> { co.setDisponible(true); libroRepo.update(co); });
        return true;
    }

    public List<Prestamo> listar() {
        return prestamoRepo.findAll();
    }

    public Optional<Prestamo> buscarPorId(String id) {
        return prestamoRepo.findById(id);
    }
}