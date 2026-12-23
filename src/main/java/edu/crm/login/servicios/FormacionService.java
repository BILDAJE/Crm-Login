package edu.crm.login.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.crm.login.entidades.Formacion;
import edu.crm.login.entidades.Curriculum;
import edu.crm.login.repositorios.FormacionRepository;

@Service
/** Servicio para gestionar formaciones académicas. */

public class FormacionService {

	private final FormacionRepository formacionRepository;

	/** @param formacionRepository repositorio de formaciones. */
	public FormacionService(FormacionRepository formacionRepository) { this.formacionRepository = formacionRepository; }

	/** @return lista de todas las formaciones. */
	public List<Formacion> listarFormaciones() {
		return formacionRepository.findAll();
	}

	/** @param idFormacion identificador de la formación. @return formación encontrada o null. */
	public Formacion buscarPorId(int idFormacion) {
		return formacionRepository.findById(idFormacion).orElse(null);
	}

	/** @param curriculum currículum relacionado. @return lista de formaciones, vacía si no existen. */
	public List<Formacion> listarPorCurriculum(Curriculum curriculum) {
		return formacionRepository.findByCurriculum(curriculum);
	}

	/** @param formacion formación que se guarda. @return formación guardada. */
	public Formacion guardar(Formacion formacion) {
		return formacionRepository.save(formacion);
	}

	/** @param idFormacion identificador de la formación que se elimina. */
	public void eliminarPorId(int idFormacion) {
		formacionRepository.deleteById(idFormacion);
	}
}
