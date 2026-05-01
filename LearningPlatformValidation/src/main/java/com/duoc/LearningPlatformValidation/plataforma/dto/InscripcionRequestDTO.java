package com.duoc.LearningPlatformValidation.plataforma.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InscripcionRequestDTO {

	@NotNull(message = "El ID del curso es obligatorio")
	private Long cursoId;

	@NotNull(message = "El ID del estudiante es obligatorio")
	private Long estudianteId;

	private LocalDate fechaInscripcion;
}
