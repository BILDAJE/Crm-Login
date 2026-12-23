package edu.crm.login.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.crm.login.entidades.Alumno;
import edu.crm.login.entidades.Usuario;
import edu.crm.login.repositorios.AlumnoRepository;

@Service
/** Servicio para gestionar alumnos. */

public class AlumnoService {

	private final AlumnoRepository alumnoRepository;

	/** @param alumnoRepository repositorio de alumnos. */
	public AlumnoService(AlumnoRepository alumnoRepository) { this.alumnoRepository = alumnoRepository; }

	/** @return lista de todos los alumnos. */
	public List<Alumno> listarAlumnos() {
		return alumnoRepository.findAll();
	}

	/** @param idAlumno identificador del alumno. @return alumno encontrado o null. */
	public Alumno buscarPorId(int idAlumno) {
		return alumnoRepository.findById(idAlumno).orElse(null);
	}

	/** @param usuario usuario asociado. @return alumno encontrado o null. */
	public Alumno buscarPorUsuario(Usuario usuario) {
		return alumnoRepository.findByUsuario(usuario);
	}

	/** @param alumno alumno que se guarda. @return alumno guardado. */
	public Alumno guardar(Alumno alumno) {
		return alumnoRepository.save(alumno);
	}

	/** @param idAlumno identificador del alumno que se elimina. */
	public void eliminarPorId(int idAlumno) {
		alumnoRepository.deleteById(idAlumno);
	}
}
