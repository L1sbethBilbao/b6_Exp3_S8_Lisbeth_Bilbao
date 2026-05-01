package com.duoc.LearningPlatformValidation.plataforma.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponseDTO {

	private Long id;
	private String nombre;
	private String correo;
	private String rol;
}
