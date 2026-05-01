package com.duoc.LearningPlatformValidation.plataforma.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "LP_USUARIOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Long id;

	@Column(name = "NOMBRE", nullable = false, length = 255)
	private String nombre;

	@Column(name = "CORREO", nullable = false, unique = true, length = 255)
	private String correo;

	@Column(name = "CONTRASENA", nullable = false, length = 255)
	private String contrasena;

	@Column(name = "ROL", nullable = false, length = 50)
	private String rol;
}
