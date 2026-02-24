package es.iesquevedo.service;

import es.iesquevedo.interfaces.ISocioRepository;
import es.iesquevedo.modelo.Socio;

import java.util.List;
import java.util.Optional;

public class SocioService {
    private final ISocioRepository repo;

    // IoC: recibe repository por constructor
    public SocioService(ISocioRepository repo) {
        this.repo = repo;
    }

    public boolean altaSocio(Socio s) {
        if (s.getId() == null || s.getId().isBlank()) return false;
        if (s.getNombre() == null || s.getNombre().isBlank()) return false;
        return repo.create(s);
    }

    public boolean bajaSocio(String id) {
        return repo.deleteById(id);
    }

    public List<Socio> listar() {
        return repo.findAll();
    }

    public Optional<Socio> buscarPorId(String id) {
        return repo.findById(id);
    }
}