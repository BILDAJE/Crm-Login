package edu.crm.login.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.crm.login.entidades.Aptitud;
import edu.crm.login.entidades.Curriculum;

import java.util.List;

/**
 * Repositorio para gestionar la persistencia de habilidades.
 */

public interface AptitudRepository extends JpaRepository<Aptitud, Integer> {

	/**
	 * Obtiene las habilidades de un currículum.
	 *
	 * @param curriculum currículum relacionado
	 * @return lista de habilidades, vacía si no existen
	 */
	List<Aptitud> findByCurriculum(Curriculum curriculum);
}
