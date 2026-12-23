package edu.crm.login.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.crm.login.entidades.Usuario;

/**
 * Repositorio para gestionar la persistencia de usuarios.
 */

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

	/**
	 * Busca un usuario mediante su correo electrónico.
	 *
	 * @param email correo electrónico del usuario
	 * @return usuario encontrado o null si no existe
	 */
	Usuario findByEmail(String email);
}
