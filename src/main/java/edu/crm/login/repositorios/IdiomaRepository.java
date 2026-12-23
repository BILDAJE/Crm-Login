package edu.crm.login.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.crm.login.entidades.Idioma;
import edu.crm.login.entidades.Curriculum;

import java.util.List;

/**
 * Repositorio para gestionar la persistencia de idiomas.
 */

public interface IdiomaRepository extends JpaRepository<Idioma, Integer> {

	/**
	 * Obtiene los idiomas de un currículum.
	 *
	 * @param curriculum currículum relacionado
	 * @return lista de idiomas, vacía si no existen
	 */
	List<Idioma> findByCurriculum(Curriculum curriculum);
}
