package com.duoc.LearningPlatformValidation.plataforma.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.LearningPlatformValidation.plataforma.entity.UsuarioEntity;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

	boolean existsByCorreoIgnoreCase(String correo);

	Optional<UsuarioEntity> findByCorreoIgnoreCase(String correo);

	boolean existsByCorreoIgnoreCaseAndIdNot(String correo, Long id);
}
