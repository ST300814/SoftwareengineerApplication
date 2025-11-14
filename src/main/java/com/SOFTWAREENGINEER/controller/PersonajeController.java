package com.SOFTWAREENGINEER.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.SOFTWAREENGINEER.model.Personaje;
import com.SOFTWAREENGINEER.service.PersonajeService;

@RestController
@RequestMapping("/api/personajes")
public class PersonajeController {
	  @Autowired
	    private PersonajeService service;

	    @GetMapping
	    public List<Personaje> listar(@RequestParam(required = false) String temporada) {
	        return temporada != null ? service.filtrarPorTemporada(temporada) : service.listarTodos();
	    }

	    @PostMapping
	    public Personaje crear(@RequestBody Personaje p) {
	        return service.guardar(p);
	    }

	    @PutMapping("/{id}")
	    public Personaje actualizar(@PathVariable Long id, @RequestBody Personaje p) {
	        Personaje existente = service.buscarPorId(id);
	        existente.setNombre(p.getNombre());
	        existente.setRol(p.getRol());
	        existente.setPoder(p.getPoder());
	        existente.setEdad(p.getEdad());
	        existente.setTemporada(p.getTemporada());
	        return service.guardar(existente);
	    }

	    @DeleteMapping("/{id}")
	    public void eliminar(@PathVariable Long id) {
	        service.eliminar(id);
	    }

	    @GetMapping("/{id}")
	    public Personaje obtener(@PathVariable Long id) {
	        return service.buscarPorId(id);
	    }


}
