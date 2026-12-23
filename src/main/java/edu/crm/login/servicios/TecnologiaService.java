package edu.crm.login.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.crm.login.entidades.Tecnologia;
import edu.crm.login.entidades.Curriculum;
import edu.crm.login.repositorios.TecnologiaRepository;

@Service
/** Servicio para gestionar tecnologías. */

public class TecnologiaService {

	private final TecnologiaRepository tecnologiaRepository;

	/** @param tecnologiaRepository repositorio de tecnologías. */
	public TecnologiaService(TecnologiaRepository tecnologiaRepository) { this.tecnologiaRepository = tecnologiaRepository; }

	/** @return lista de todas las tecnologías. */
	public List<Tecnologia> listarTecnologias() {
		return tecnologiaRepository.findAll();
	}

	/** @param idTecnologia identificador de la tecnología. @return tecnología encontrada o null. */
	public Tecnologia buscarPorId(int idTecnologia) {
		return tecnologiaRepository.findById(idTecnologia).orElse(null);
	}

	/** @param curriculum currículum relacionado. @return lista de tecnologías, vacía si no existen. */
	public List<Tecnologia> listarPorCurriculum(Curriculum curriculum) {
		return tecnologiaRepository.findByCurriculum(curriculum);
	}

	/** @param tecnologia tecnología que se guarda. @return tecnología guardada. */
	public Tecnologia guardar(Tecnologia tecnologia) {
		return tecnologiaRepository.save(tecnologia);
	}

	/** @param idTecnologia identificador de la tecnología que se elimina. */
	public void eliminarPorId(int idTecnologia) {
		tecnologiaRepository.deleteById(idTecnologia);
	}
}
