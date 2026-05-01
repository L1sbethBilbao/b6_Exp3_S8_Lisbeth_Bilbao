package com.duoc.LearningPlatformValidation.plataforma.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.LearningPlatformValidation.plataforma.dto.InscripcionRequestDTO;
import com.duoc.LearningPlatformValidation.plataforma.dto.InscripcionResponseDTO;
import com.duoc.LearningPlatformValidation.plataforma.service.InscripcionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

	private final InscripcionService inscripcionService;

	public InscripcionController(InscripcionService inscripcionService) {
		this.inscripcionService = inscripcionService;
	}

	@GetMapping("/curso/{cursoID}")
	public ResponseEntity<List<InscripcionResponseDTO>> listarPorCurso(@PathVariable("cursoID") Long cursoID) {
		return ResponseEntity.ok(inscripcionService.listarPorCurso(cursoID));
	}

	@PostMapping
	public ResponseEntity<InscripcionResponseDTO> crear(@Valid @RequestBody InscripcionRequestDTO body) {
		return ResponseEntity.status(HttpStatus.CREATED).body(inscripcionService.crear(body));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Long id) {
		if (!inscripcionService.eliminar(id)) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.noContent().build();
	}
}
