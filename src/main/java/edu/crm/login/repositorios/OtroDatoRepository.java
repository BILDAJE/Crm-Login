package edu.crm.login.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.crm.login.entidades.OtroDato;
import edu.crm.login.entidades.Curriculum;

import java.util.List;

/**
 * Repositorio para gestionar la persistencia de otros datos.
 */

public interface OtroDatoRepository extends JpaRepository<OtroDato, Integer> {

	/**
	 * Obtiene los datos adicionales de un currículum.
	 *
	 * @param curriculum currículum relacionado
	 * @return lista de datos, vacía si no existen
	 */
	List<OtroDato> findByCurriculum(Curriculum curriculum);
}
