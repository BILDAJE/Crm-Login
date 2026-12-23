package edu.crm.login.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.crm.login.entidades.Tecnologia;
import edu.crm.login.entidades.Curriculum;

import java.util.List;

/**
 * Repositorio para gestionar la persistencia de tecnologías.
 */

public interface TecnologiaRepository extends JpaRepository<Tecnologia, Integer> {

	/**
	 * Obtiene las tecnologías de un currículum.
	 *
	 * @param curriculum currículum relacionado
	 * @return lista de tecnologías, vacía si no existen
	 */
	List<Tecnologia> findByCurriculum(Curriculum curriculum);
}
