package com.duoc.LearningPlatformValidation.plataforma.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InscripcionResponseDTO {

	private Long id;
	private Long cursoId;
	private Long estudianteId;
	private LocalDate fechaInscripcion;
}
