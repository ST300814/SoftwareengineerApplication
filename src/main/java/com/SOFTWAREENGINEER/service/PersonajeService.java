package com.SOFTWAREENGINEER.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.SOFTWAREENGINEER.exception.RecursoNoEncontradoException;
import com.SOFTWAREENGINEER.model.Personaje;
import com.SOFTWAREENGINEER.repository.PersonajeRepository;

@Service
public class PersonajeService {
	
	@Autowired
    private PersonajeRepository repo;

    @Cacheable("personajes")
    public List<Personaje> listarTodos() {
        return repo.findAll();
    }

    public List<Personaje> filtrarPorTemporada(String temporada) {
        return repo.findByTemporadaOrderByEdadAsc(temporada);
    }

    public Personaje guardar(Personaje p) {
        return repo.save(p);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    
    public Personaje buscarPorId(Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new RecursoNoEncontradoException("Personaje con ID " + id + " no encontrado"));
    }


	
}
