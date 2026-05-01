package com.duoc.LearningPlatformValidation.plataforma.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRequestDTO {

	@NotBlank(message = "El nombre es obligatorio")
	@Size(max = 255)
	private String nombre;

	@NotBlank(message = "El correo es obligatorio")
	@Email(message = "Debe ser un correo válido")
	@Size(max = 255)
	private String correo;

	@NotBlank(message = "La contraseña es obligatoria")
	@Size(max = 255)
	private String contrasena;

	@NotBlank(message = "El rol es obligatorio")
	@Pattern(regexp = "(?i)estudiante|profesor", message = "El rol debe ser estudiante o profesor")
	private String rol;
}
