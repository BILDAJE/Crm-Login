package edu.crm.login.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.crm.login.entidades.Alumno;
import edu.crm.login.entidades.Usuario;

/**
 * Repositorio para gestionar la persistencia de alumnos.
 */

public interface AlumnoRepository extends JpaRepository<Alumno, Integer> {

	/**
	 * Busca el alumno asociado a un usuario.
	 *
	 * @param usuario usuario relacionado
	 * @return alumno encontrado o null si no existe
	 */
	Alumno findByUsuario(Usuario usuario);
}
