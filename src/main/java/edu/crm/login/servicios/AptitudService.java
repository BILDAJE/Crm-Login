package edu.crm.login.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.crm.login.entidades.Aptitud;
import edu.crm.login.entidades.Curriculum;
import edu.crm.login.repositorios.AptitudRepository;

@Service
/** Servicio para gestionar habilidades. */

public class AptitudService {

	private final AptitudRepository aptitudRepository;

	/** @param aptitudRepository repositorio de habilidades. */
	public AptitudService(AptitudRepository aptitudRepository) { this.aptitudRepository = aptitudRepository; }

	/** @return lista de todas las habilidades. */
	public List<Aptitud> listarAptitudes() {
		return aptitudRepository.findAll();
	}

	/** @param idAptitud identificador de la habilidad. @return habilidad encontrada o null. */
	public Aptitud buscarPorId(int idAptitud) {
		return aptitudRepository.findById(idAptitud).orElse(null);
	}

	/** @param curriculum currículum relacionado. @return lista de habilidades, vacía si no existen. */
	public List<Aptitud> listarPorCurriculum(Curriculum curriculum) {
		return aptitudRepository.findByCurriculum(curriculum);
	}

	/** @param aptitud habilidad que se guarda. @return habilidad guardada. */
	public Aptitud guardar(Aptitud aptitud) {
		return aptitudRepository.save(aptitud);
	}

	/** @param idAptitud identificador de la habilidad que se elimina. */
	public void eliminarPorId(int idAptitud) {
		aptitudRepository.deleteById(idAptitud);
	}
}
