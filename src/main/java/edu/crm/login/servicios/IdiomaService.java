package edu.crm.login.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.crm.login.entidades.Idioma;
import edu.crm.login.entidades.Curriculum;
import edu.crm.login.repositorios.IdiomaRepository;

@Service
/** Servicio para gestionar idiomas. */

public class IdiomaService {

	private final IdiomaRepository idiomaRepository;

	/** @param idiomaRepository repositorio de idiomas. */
	public IdiomaService(IdiomaRepository idiomaRepository) { this.idiomaRepository = idiomaRepository; }

	/** @return lista de todos los idiomas. */
	public List<Idioma> listarIdiomas() {
		return idiomaRepository.findAll();
	}

	/** @param idIdioma identificador del idioma. @return idioma encontrado o null. */
	public Idioma buscarPorId(int idIdioma) {
		return idiomaRepository.findById(idIdioma).orElse(null);
	}

	/** @param curriculum currículum relacionado. @return lista de idiomas, vacía si no existen. */
	public List<Idioma> listarPorCurriculum(Curriculum curriculum) {
		return idiomaRepository.findByCurriculum(curriculum);
	}

	/** @param idioma idioma que se guarda. @return idioma guardado. */
	public Idioma guardar(Idioma idioma) {
		return idiomaRepository.save(idioma);
	}

	/** @param idIdioma identificador del idioma que se elimina. */
	public void eliminarPorId(int idIdioma) {
		idiomaRepository.deleteById(idIdioma);
	}
}
