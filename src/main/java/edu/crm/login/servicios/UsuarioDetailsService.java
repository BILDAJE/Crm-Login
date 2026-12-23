package edu.crm.login.servicios;

import java.util.Collections;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import edu.crm.login.entidades.Usuario;

@Service
/**
 * Adapta los usuarios almacenados para la autenticación de Spring Security.
 */

public class UsuarioDetailsService implements UserDetailsService {

	private final UsuarioService usuarioService;

	/** @param usuarioService servicio de usuarios. */
	public UsuarioDetailsService(UsuarioService usuarioService) { this.usuarioService = usuarioService; }

	/**
	 * Carga las credenciales de un usuario por su correo electrónico.
	 *
	 * @param email correo utilizado para iniciar sesión
	 * @return datos de seguridad del usuario encontrado
	 * @throws UsernameNotFoundException si no existe un usuario con ese correo
	 */
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		Usuario usuario = usuarioService.buscarPorEmail(email);

		if (usuario == null) {
			throw new UsernameNotFoundException("Usuario no encontrado");
		}

		return new User(usuario.getEmail(), usuario.getContrasena(), Collections.emptyList());
	}
}
