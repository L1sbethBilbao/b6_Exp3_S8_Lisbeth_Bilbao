package com.duoc.LearningPlatformValidation.plataforma.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.duoc.LearningPlatformValidation.plataforma.dto.CursoRequestDTO;
import com.duoc.LearningPlatformValidation.plataforma.dto.CursoResponseDTO;
import com.duoc.LearningPlatformValidation.plataforma.entity.CursoEntity;
import com.duoc.LearningPlatformValidation.plataforma.entity.UsuarioEntity;
import com.duoc.LearningPlatformValidation.plataforma.repository.CursoRepository;
import com.duoc.LearningPlatformValidation.plataforma.repository.UsuarioRepository;

@Service
public class CursoService {

	private final CursoRepository cursoRepository;
	private final UsuarioRepository usuarioRepository;

	public CursoService(CursoRepository cursoRepository, UsuarioRepository usuarioRepository) {
		this.cursoRepository = cursoRepository;
		this.usuarioRepository = usuarioRepository;
	}

	public List<CursoResponseDTO> listarTodos() {
		return cursoRepository.findAll().stream().map(this::toResponse).toList();
	}

	public CursoResponseDTO buscarPorId(Long id) {
		return cursoRepository.findById(id).map(this::toResponse).orElse(null);
	}

	public CursoResponseDTO crear(CursoRequestDTO request) {
		validarProfesor(request.getProfesorId());
		CursoEntity e = new CursoEntity();
		e.setNombre(request.getNombre().trim());
		e.setDescripcion(request.getDescripcion() != null ? request.getDescripcion().trim() : null);
		e.setProfesorId(request.getProfesorId());
		return toResponse(cursoRepository.save(e));
	}

	public CursoResponseDTO actualizar(Long id, CursoRequestDTO request) {
		validarProfesor(request.getProfesorId());
		return cursoRepository.findById(id).map(entity -> {
			entity.setNombre(request.getNombre().trim());
			entity.setDescripcion(request.getDescripcion() != null ? request.getDescripcion().trim() : null);
			entity.setProfesorId(request.getProfesorId());
			return toResponse(cursoRepository.save(entity));
		}).orElse(null);
	}

	public boolean eliminar(Long id) {
		if (!cursoRepository.existsById(id)) {
			return false;
		}
		cursoRepository.deleteById(id);
		return true;
	}

	private void validarProfesor(Long profesorId) {
		UsuarioEntity u = usuarioRepository.findById(profesorId)
				.orElseThrow(() -> new IllegalArgumentException("No existe un usuario con ese ID"));
		if (!"profesor".equalsIgnoreCase(u.getRol())) {
			throw new IllegalArgumentException("El profesorId debe corresponder a un usuario con rol profesor");
		}
	}

	private CursoResponseDTO toResponse(CursoEntity e) {
		return new CursoResponseDTO(e.getId(), e.getNombre(), e.getDescripcion(), e.getProfesorId());
	}
}
