package com.duoc.LearningPlatformValidation.plataforma.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.duoc.LearningPlatformValidation.plataforma.dto.UsuarioRequestDTO;
import com.duoc.LearningPlatformValidation.plataforma.dto.UsuarioResponseDTO;
import com.duoc.LearningPlatformValidation.plataforma.entity.UsuarioEntity;
import com.duoc.LearningPlatformValidation.plataforma.repository.UsuarioRepository;

@Service
public class UsuarioService {

	private final UsuarioRepository usuarioRepository;

	public UsuarioService(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

	public List<UsuarioResponseDTO> listarTodos() {
		return usuarioRepository.findAll().stream().map(this::toResponse).toList();
	}

	public UsuarioResponseDTO buscarPorId(Long id) {
		return usuarioRepository.findById(id).map(this::toResponse).orElse(null);
	}

	public UsuarioResponseDTO crear(UsuarioRequestDTO request) {
		if (usuarioRepository.existsByCorreoIgnoreCase(request.getCorreo().trim())) {
			throw new IllegalArgumentException("Ya existe un usuario con ese correo");
		}
		UsuarioEntity e = new UsuarioEntity();
		e.setNombre(request.getNombre().trim());
		e.setCorreo(request.getCorreo().trim());
		e.setContrasena(request.getContrasena());
		e.setRol(normalizarRol(request.getRol()));
		return toResponse(usuarioRepository.save(e));
	}

	public UsuarioResponseDTO actualizar(Long id, UsuarioRequestDTO request) {
		return usuarioRepository.findById(id).map(entity -> {
			if (usuarioRepository.existsByCorreoIgnoreCaseAndIdNot(request.getCorreo().trim(), id)) {
				throw new IllegalArgumentException("Ya existe otro usuario con ese correo");
			}
			entity.setNombre(request.getNombre().trim());
			entity.setCorreo(request.getCorreo().trim());
			entity.setContrasena(request.getContrasena());
			entity.setRol(normalizarRol(request.getRol()));
			return toResponse(usuarioRepository.save(entity));
		}).orElse(null);
	}

	public boolean eliminar(Long id) {
		if (!usuarioRepository.existsById(id)) {
			return false;
		}
		usuarioRepository.deleteById(id);
		return true;
	}

	private String normalizarRol(String rol) {
		return rol.trim().toLowerCase();
	}

	private UsuarioResponseDTO toResponse(UsuarioEntity e) {
		return new UsuarioResponseDTO(e.getId(), e.getNombre(), e.getCorreo(), e.getRol());
	}
}
