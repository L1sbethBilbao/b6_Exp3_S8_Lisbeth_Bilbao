package com.duoc.LearningPlatformValidation.plataforma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.LearningPlatformValidation.plataforma.entity.InscripcionEntity;

public interface InscripcionRepository extends JpaRepository<InscripcionEntity, Long> {

	List<InscripcionEntity> findByCursoId(Long cursoId);

	boolean existsByCursoIdAndEstudianteId(Long cursoId, Long estudianteId);
}
