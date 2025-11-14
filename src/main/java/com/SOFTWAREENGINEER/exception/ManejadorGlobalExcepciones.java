package com.SOFTWAREENGINEER.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ManejadorGlobalExcepciones {
	

	    @ExceptionHandler(RecursoNoEncontradoException.class)
	    public ResponseEntity<Object> manejarRecursoNoEncontrado(RecursoNoEncontradoException ex) {
	        Map<String, Object> cuerpo = new HashMap<>();
	        cuerpo.put("timestamp", LocalDateTime.now());
	        cuerpo.put("status", HttpStatus.NOT_FOUND.value());
	        cuerpo.put("error", "Recurso no encontrado");
	        cuerpo.put("message", ex.getMessage());

	        return new ResponseEntity<>(cuerpo, HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<Object> manejarExcepcionGeneral(Exception ex) {
	        Map<String, Object> cuerpo = new HashMap<>();
	        cuerpo.put("timestamp", LocalDateTime.now());
	        cuerpo.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
	        cuerpo.put("error", "Error interno");
	        cuerpo.put("message", ex.getMessage());

	        return new ResponseEntity<>(cuerpo, HttpStatus.INTERNAL_SERVER_ERROR);
	    }


}
