package com.duoc.LearningPlatformValidation.plataforma.config;

import java.time.LocalDate;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.duoc.LearningPlatformValidation.plataforma.entity.CursoEntity;
import com.duoc.LearningPlatformValidation.plataforma.entity.EvaluacionEntity;
import com.duoc.LearningPlatformValidation.plataforma.entity.InscripcionEntity;
import com.duoc.LearningPlatformValidation.plataforma.entity.UsuarioEntity;
import com.duoc.LearningPlatformValidation.plataforma.repository.CursoRepository;
import com.duoc.LearningPlatformValidation.plataforma.repository.EvaluacionRepository;
import com.duoc.LearningPlatformValidation.plataforma.repository.InscripcionRepository;
import com.duoc.LearningPlatformValidation.plataforma.repository.UsuarioRepository;

@Component
@Profile("h2")
public class PlataformaDataLoader implements ApplicationRunner {

	private final UsuarioRepository usuarioRepository;
	private final CursoRepository cursoRepository;
	private final InscripcionRepository inscripcionRepository;
	private final EvaluacionRepository evaluacionRepository;

	public PlataformaDataLoader(UsuarioRepository usuarioRepository, CursoRepository cursoRepository,
			InscripcionRepository inscripcionRepository, EvaluacionRepository evaluacionRepository) {
		this.usuarioRepository = usuarioRepository;
		this.cursoRepository = cursoRepository;
		this.inscripcionRepository = inscripcionRepository;
		this.evaluacionRepository = evaluacionRepository;
	}

	@Override
	public void run(ApplicationArguments args) {
		if (usuarioRepository.count() > 0) {
			return;
		}
		UsuarioEntity profesor = usuarioRepository.save(new UsuarioEntity(null, "Ana Profesora",
				"ana.profesor@duoc.cl", "cambiar123", "profesor"));
		UsuarioEntity estudiante = usuarioRepository.save(new UsuarioEntity(null, "Luis Estudiante",
				"luis.estudiante@duoc.cl", "cambiar456", "estudiante"));

		CursoEntity curso = cursoRepository.save(new CursoEntity(null, "Programación Backend",
				"API REST con Spring Boot", profesor.getId()));

		inscripcionRepository.save(new InscripcionEntity(null, curso.getId(), estudiante.getId(), LocalDate.now()));

		evaluacionRepository.save(new EvaluacionEntity(null, curso.getId(), "Evaluación integradora módulo 1", 100,
				LocalDate.now().plusWeeks(2)));
	}
}
