package com.duoc.LearningPlatformValidation.plataforma.entity;

import java.time.LocalDate;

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
@Table(name = "LP_INSCRIPCIONES")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InscripcionEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Long id;

	@Column(name = "CURSO_ID", nullable = false)
	private Long cursoId;

	@Column(name = "ESTUDIANTE_ID", nullable = false)
	private Long estudianteId;

	@Column(name = "FECHA_INSCRIPCION", nullable = false)
	private LocalDate fechaInscripcion;
}
