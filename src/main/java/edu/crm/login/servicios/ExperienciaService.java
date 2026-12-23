package edu.crm.login.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.crm.login.entidades.Experiencia;
import edu.crm.login.entidades.Curriculum;
import edu.crm.login.repositorios.ExperienciaRepository;

@Service
/** Servicio para gestionar experiencias laborales. */

public class ExperienciaService {

	private final ExperienciaRepository experienciaRepository;

	/** @param experienciaRepository repositorio de experiencias. */
	public ExperienciaService(ExperienciaRepository experienciaRepository) { this.experienciaRepository = experienciaRepository; }

	/** @return lista de todas las experiencias. */
	public List<Experiencia> listarExperiencias() {
		return experienciaRepository.findAll();
	}

	/** @param idExperiencia identificador de la experiencia. @return experiencia encontrada o null. */
	public Experiencia buscarPorId(int idExperiencia) {
		return experienciaRepository.findById(idExperiencia).orElse(null);
	}

	/** @param curriculum currículum relacionado. @return lista de experiencias, vacía si no existen. */
	public List<Experiencia> listarPorCurriculum(Curriculum curriculum) {
		return experienciaRepository.findByCurriculum(curriculum);
	}

	/** @param experiencia experiencia que se guarda. @return experiencia guardada. */
	public Experiencia guardar(Experiencia experiencia) {
		return experienciaRepository.save(experiencia);
	}

	/** @param idExperiencia identificador de la experiencia que se elimina. */
	public void eliminarPorId(int idExperiencia) {
		experienciaRepository.deleteById(idExperiencia);
	}
}
