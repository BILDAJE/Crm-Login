package edu.crm.login.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.crm.login.entidades.Curriculum;
import edu.crm.login.entidades.Alumno;
import edu.crm.login.repositorios.CurriculumRepository;

@Service
/** Servicio para gestionar currículums. */

public class CurriculumService {

	private final CurriculumRepository curriculumRepository;

	/** @param curriculumRepository repositorio de currículums. */
	public CurriculumService(CurriculumRepository curriculumRepository) { this.curriculumRepository = curriculumRepository; }

	/** @return lista de todos los currículums. */
	public List<Curriculum> listarCurriculums() {
		return curriculumRepository.findAll();
	}

	/** @param idCurriculum identificador del currículum. @return currículum encontrado o null. */
	public Curriculum buscarPorId(int idCurriculum) {
		return curriculumRepository.findById(idCurriculum).orElse(null);
	}

	/** @param alumno alumno asociado. @return currículum encontrado o null. */
	public Curriculum buscarPorAlumno(Alumno alumno) {
		return curriculumRepository.findByAlumno(alumno);
	}

	/** @param curriculum currículum que se guarda. @return currículum guardado. */
	public Curriculum guardar(Curriculum curriculum) {
		return curriculumRepository.save(curriculum);
	}

	/** @param idCurriculum identificador del currículum que se elimina. */
	public void eliminarPorId(int idCurriculum) {
		curriculumRepository.deleteById(idCurriculum);
	}
}
