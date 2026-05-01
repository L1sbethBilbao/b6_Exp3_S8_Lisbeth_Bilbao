package com.duoc.LearningPlatformValidation.plataforma.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EvaluacionResponseDTO {

	private Long id;
	private Long cursoId;
	private String nombre;
	private int puntajeMaximo;
	private LocalDate fechaAplicacion;
}
