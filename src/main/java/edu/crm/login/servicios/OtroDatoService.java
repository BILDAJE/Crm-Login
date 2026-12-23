package edu.crm.login.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.crm.login.entidades.OtroDato;
import edu.crm.login.entidades.Curriculum;
import edu.crm.login.repositorios.OtroDatoRepository;

@Service
/** Servicio para gestionar datos adicionales. */

public class OtroDatoService {

	private final OtroDatoRepository otroDatoRepository;

	/** @param otroDatoRepository repositorio de datos adicionales. */
	public OtroDatoService(OtroDatoRepository otroDatoRepository) { this.otroDatoRepository = otroDatoRepository; }

	/** @return lista de todos los datos adicionales. */
	public List<OtroDato> listarOtrosDatos() {
		return otroDatoRepository.findAll();
	}

	/** @param idOtroDato identificador del dato. @return dato encontrado o null. */
	public OtroDato buscarPorId(int idOtroDato) {
		return otroDatoRepository.findById(idOtroDato).orElse(null);
	}

	/** @param curriculum currículum relacionado. @return lista de datos, vacía si no existen. */
	public List<OtroDato> listarPorCurriculum(Curriculum curriculum) {
		return otroDatoRepository.findByCurriculum(curriculum);
	}

	/** @param otroDato dato que se guarda. @return dato guardado. */
	public OtroDato guardar(OtroDato otroDato) {
		return otroDatoRepository.save(otroDato);
	}

	/** @param idOtroDato identificador del dato que se elimina. */
	public void eliminarPorId(int idOtroDato) {
		otroDatoRepository.deleteById(idOtroDato);
	}
}
