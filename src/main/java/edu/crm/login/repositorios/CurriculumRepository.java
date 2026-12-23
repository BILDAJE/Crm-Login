package edu.crm.login.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.crm.login.entidades.Curriculum;
import edu.crm.login.entidades.Alumno;

/**
 * Repositorio para gestionar la persistencia de currículums.
 */

public interface CurriculumRepository extends JpaRepository<Curriculum, Integer> {

	/**
	 * Busca el currículum asociado a un alumno.
	 *
	 * @param alumno alumno relacionado
	 * @return currículum encontrado o null si no existe
	 */
	Curriculum findByAlumno(Alumno alumno);
}
