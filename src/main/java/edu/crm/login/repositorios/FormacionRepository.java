package edu.crm.login.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.crm.login.entidades.Formacion;
import edu.crm.login.entidades.Curriculum;

import java.util.List;

/**
 * Repositorio para gestionar la persistencia de formaciones.
 */

public interface FormacionRepository extends JpaRepository<Formacion, Integer> {

	/**
	 * Obtiene las formaciones de un currículum.
	 *
	 * @param curriculum currículum relacionado
	 * @return lista de formaciones, vacía si no existen
	 */
	List<Formacion> findByCurriculum(Curriculum curriculum);
}
