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
@Table(name = "LP_CURSOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CursoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Long id;

	@Column(name = "NOMBRE", nullable = false, length = 255)
	private String nombre;

	@Column(name = "DESCRIPCION", length = 2000)
	private String descripcion;

	@Column(name = "PROFESOR_ID", nullable = false)
	private Long profesorId;
}
