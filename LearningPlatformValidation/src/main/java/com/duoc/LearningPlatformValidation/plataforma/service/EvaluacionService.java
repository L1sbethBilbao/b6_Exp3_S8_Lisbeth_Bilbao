package com.duoc.LearningPlatformValidation.plataforma.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.duoc.LearningPlatformValidation.plataforma.dto.EvaluacionRequestDTO;
import com.duoc.LearningPlatformValidation.plataforma.dto.EvaluacionResponseDTO;
import com.duoc.LearningPlatformValidation.plataforma.entity.EvaluacionEntity;
import com.duoc.LearningPlatformValidation.plataforma.repository.CursoRepository;
import com.duoc.LearningPlatformValidation.plataforma.repository.EvaluacionRepository;

@Service
public class EvaluacionService {

	private final EvaluacionRepository evaluacionRepository;
	private final CursoRepository cursoRepository;

	public EvaluacionService(EvaluacionRepository evaluacionRepository, CursoRepository cursoRepository) {
		this.evaluacionRepository = evaluacionRepository;
		this.cursoRepository = cursoRepository;
	}

	public List<EvaluacionResponseDTO> listarTodas() {
		return evaluacionRepository.findAll().stream().map(this::toResponse).toList();
	}

	public List<EvaluacionResponseDTO> listarPorCurso(Long cursoId) {
		if (!cursoRepository.existsById(cursoId)) {
			throw new IllegalArgumentException("No existe un curso con ese ID");
		}
		return evaluacionRepository.findByCursoId(cursoId).stream().map(this::toResponse).toList();
	}

	public EvaluacionResponseDTO crear(EvaluacionRequestDTO request) {
		if (!cursoRepository.existsById(request.getCursoId())) {
			throw new IllegalArgumentException("No existe un curso con ese ID");
		}
		EvaluacionEntity e = new EvaluacionEntity();
		e.setCursoId(request.getCursoId());
		e.setNombre(request.getNombre().trim());
		e.setPuntajeMaximo(request.getPuntajeMaximo());
		e.setFechaAplicacion(request.getFechaAplicacion());
		return toResponse(evaluacionRepository.save(e));
	}

	public EvaluacionResponseDTO actualizar(Long id, EvaluacionRequestDTO request) {
		if (!cursoRepository.existsById(request.getCursoId())) {
			throw new IllegalArgumentException("No existe un curso con ese ID");
		}
		return evaluacionRepository.findById(id).map(entity -> {
			entity.setCursoId(request.getCursoId());
			entity.setNombre(request.getNombre().trim());
			entity.setPuntajeMaximo(request.getPuntajeMaximo());
			entity.setFechaAplicacion(request.getFechaAplicacion());
			return toResponse(evaluacionRepository.save(entity));
		}).orElse(null);
	}

	private EvaluacionResponseDTO toResponse(EvaluacionEntity e) {
		return new EvaluacionResponseDTO(e.getId(), e.getCursoId(), e.getNombre(), e.getPuntajeMaximo(),
				e.getFechaAplicacion());
	}
}
