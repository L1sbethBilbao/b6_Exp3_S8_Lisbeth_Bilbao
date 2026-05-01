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
@Table(name = "LP_EVALUACIONES")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EvaluacionEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Long id;

	@Column(name = "CURSO_ID", nullable = false)
	private Long cursoId;

	@Column(name = "NOMBRE", nullable = false, length = 255)
	private String nombre;

	@Column(name = "PUNTAJE_MAXIMO", nullable = false)
	private int puntajeMaximo;

	@Column(name = "FECHA_APLICACION", nullable = false)
	private LocalDate fechaAplicacion;
}
