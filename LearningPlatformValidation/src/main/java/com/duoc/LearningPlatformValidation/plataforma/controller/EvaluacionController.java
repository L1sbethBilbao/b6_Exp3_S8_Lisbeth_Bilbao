package com.duoc.LearningPlatformValidation.plataforma.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.LearningPlatformValidation.plataforma.dto.EvaluacionRequestDTO;
import com.duoc.LearningPlatformValidation.plataforma.dto.EvaluacionResponseDTO;
import com.duoc.LearningPlatformValidation.plataforma.service.EvaluacionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

	private final EvaluacionService evaluacionService;

	public EvaluacionController(EvaluacionService evaluacionService) {
		this.evaluacionService = evaluacionService;
	}

	@GetMapping
	public ResponseEntity<List<EvaluacionResponseDTO>> listarTodas() {
		return ResponseEntity.ok(evaluacionService.listarTodas());
	}

	@GetMapping("/curso/{cursoId}")
	public ResponseEntity<List<EvaluacionResponseDTO>> listarPorCurso(@PathVariable Long cursoId) {
		return ResponseEntity.ok(evaluacionService.listarPorCurso(cursoId));
	}

	@PostMapping
	public ResponseEntity<EvaluacionResponseDTO> crear(@Valid @RequestBody EvaluacionRequestDTO body) {
		return ResponseEntity.status(HttpStatus.CREATED).body(evaluacionService.crear(body));
	}

	@PutMapping("/{id}")
	public ResponseEntity<EvaluacionResponseDTO> actualizar(@PathVariable Long id,
			@Valid @RequestBody EvaluacionRequestDTO body) {
		EvaluacionResponseDTO dto = evaluacionService.actualizar(id, body);
		if (dto == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(dto);
	}
}
