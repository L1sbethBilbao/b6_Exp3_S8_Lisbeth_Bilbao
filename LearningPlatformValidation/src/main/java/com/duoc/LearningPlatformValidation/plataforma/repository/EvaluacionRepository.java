package com.duoc.LearningPlatformValidation.plataforma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.LearningPlatformValidation.plataforma.entity.EvaluacionEntity;

public interface EvaluacionRepository extends JpaRepository<EvaluacionEntity, Long> {

	List<EvaluacionEntity> findByCursoId(Long cursoId);
}
