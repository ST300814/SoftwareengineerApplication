package com.SOFTWAREENGINEER.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SOFTWAREENGINEER.model.Personaje;


public interface PersonajeRepository extends JpaRepository<Personaje, Long>{
	List<Personaje> findByTemporadaOrderByEdadAsc(String temporada);


}
