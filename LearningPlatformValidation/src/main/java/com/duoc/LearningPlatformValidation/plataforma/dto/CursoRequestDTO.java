package com.duoc.LearningPlatformValidation.plataforma.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CursoRequestDTO {

	@NotBlank(message = "El nombre es obligatorio")
	@Size(max = 255)
	private String nombre;

	@Size(max = 2000)
	private String descripcion;

	@NotNull(message = "El ID del profesor es obligatorio")
	private Long profesorId;
}
