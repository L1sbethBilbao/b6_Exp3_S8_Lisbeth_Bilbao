package com.duoc.LearningPlatformValidation.plataforma.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EvaluacionRequestDTO {

	@NotNull(message = "El ID del curso es obligatorio")
	private Long cursoId;

	@NotBlank(message = "El nombre es obligatorio")
	@Size(max = 255)
	private String nombre;

	@NotNull(message = "El puntaje máximo es obligatorio")
	@Min(value = 1, message = "El puntaje máximo debe ser al menos 1")
	@Max(value = 1_000, message = "El puntaje máximo es demasiado alto")
	private Integer puntajeMaximo;

	@NotNull(message = "La fecha de aplicación es obligatoria")
	private LocalDate fechaAplicacion;
}
