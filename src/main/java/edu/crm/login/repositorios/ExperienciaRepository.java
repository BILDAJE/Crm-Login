package edu.crm.login.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.crm.login.entidades.Experiencia;
import edu.crm.login.entidades.Curriculum;

import java.util.List;

/**
 * Repositorio para gestionar la persistencia de experiencias laborales.
 */

public interface ExperienciaRepository extends JpaRepository<Experiencia, Integer> {

	/**
	 * Obtiene las experiencias de un currículum.
	 *
	 * @param curriculum currículum relacionado
	 * @return lista de experiencias, vacía si no existen
	 */
	List<Experiencia> findByCurriculum(Curriculum curriculum);
}
