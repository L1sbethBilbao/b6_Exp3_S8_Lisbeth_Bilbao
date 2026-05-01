package com.duoc.LearningPlatformValidation.plataforma.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.LearningPlatformValidation.plataforma.dto.CursoRequestDTO;
import com.duoc.LearningPlatformValidation.plataforma.dto.CursoResponseDTO;
import com.duoc.LearningPlatformValidation.plataforma.service.CursoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

	private final CursoService cursoService;

	public CursoController(CursoService cursoService) {
		this.cursoService = cursoService;
	}

	@GetMapping
	public ResponseEntity<List<CursoResponseDTO>> listarTodos() {
		return ResponseEntity.ok(cursoService.listarTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<CursoResponseDTO> buscarPorId(@PathVariable Long id) {
		CursoResponseDTO dto = cursoService.buscarPorId(id);
		if (dto == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(dto);
	}

	@PostMapping
	public ResponseEntity<CursoResponseDTO> crear(@Valid @RequestBody CursoRequestDTO body) {
		return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.crear(body));
	}

	@PutMapping("/{id}")
	public ResponseEntity<CursoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody CursoRequestDTO body) {
		CursoResponseDTO dto = cursoService.actualizar(id, body);
		if (dto == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(dto);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Long id) {
		if (!cursoService.eliminar(id)) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.noContent().build();
	}
}
