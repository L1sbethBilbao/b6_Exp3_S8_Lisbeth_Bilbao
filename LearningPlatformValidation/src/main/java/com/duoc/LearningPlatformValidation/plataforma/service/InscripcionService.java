package com.duoc.LearningPlatformValidation.plataforma.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.duoc.LearningPlatformValidation.plataforma.dto.InscripcionRequestDTO;
import com.duoc.LearningPlatformValidation.plataforma.dto.InscripcionResponseDTO;
import com.duoc.LearningPlatformValidation.plataforma.entity.InscripcionEntity;
import com.duoc.LearningPlatformValidation.plataforma.entity.UsuarioEntity;
import com.duoc.LearningPlatformValidation.plataforma.repository.CursoRepository;
import com.duoc.LearningPlatformValidation.plataforma.repository.InscripcionRepository;
import com.duoc.LearningPlatformValidation.plataforma.repository.UsuarioRepository;

@Service
public class InscripcionService {

	private final InscripcionRepository inscripcionRepository;
	private final CursoRepository cursoRepository;
	private final UsuarioRepository usuarioRepository;

	public InscripcionService(InscripcionRepository inscripcionRepository, CursoRepository cursoRepository,
			UsuarioRepository usuarioRepository) {
		this.inscripcionRepository = inscripcionRepository;
		this.cursoRepository = cursoRepository;
		this.usuarioRepository = usuarioRepository;
	}

	public List<InscripcionResponseDTO> listarPorCurso(Long cursoId) {
		if (!cursoRepository.existsById(cursoId)) {
			throw new IllegalArgumentException("No existe un curso con ese ID");
		}
		return inscripcionRepository.findByCursoId(cursoId).stream().map(this::toResponse).toList();
	}

	public InscripcionResponseDTO crear(InscripcionRequestDTO request) {
		if (!cursoRepository.existsById(request.getCursoId())) {
			throw new IllegalArgumentException("No existe un curso con ese ID");
		}
		UsuarioEntity estudiante = usuarioRepository.findById(request.getEstudianteId())
				.orElseThrow(() -> new IllegalArgumentException("No existe un usuario con ese ID de estudiante"));
		if (!"estudiante".equalsIgnoreCase(estudiante.getRol())) {
			throw new IllegalArgumentException("El estudianteId debe ser un usuario con rol estudiante");
		}
		if (inscripcionRepository.existsByCursoIdAndEstudianteId(request.getCursoId(), request.getEstudianteId())) {
			throw new IllegalArgumentException("El estudiante ya está inscrito en ese curso");
		}
		LocalDate fecha = request.getFechaInscripcion() != null ? request.getFechaInscripcion() : LocalDate.now();
		InscripcionEntity e = new InscripcionEntity();
		e.setCursoId(request.getCursoId());
		e.setEstudianteId(request.getEstudianteId());
		e.setFechaInscripcion(fecha);
		return toResponse(inscripcionRepository.save(e));
	}

	public boolean eliminar(Long id) {
		if (!inscripcionRepository.existsById(id)) {
			return false;
		}
		inscripcionRepository.deleteById(id);
		return true;
	}

	private InscripcionResponseDTO toResponse(InscripcionEntity e) {
		return new InscripcionResponseDTO(e.getId(), e.getCursoId(), e.getEstudianteId(), e.getFechaInscripcion());
	}
}
