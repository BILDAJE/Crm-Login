package edu.crm.login.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.crm.login.entidades.Usuario;
import edu.crm.login.repositorios.UsuarioRepository;

@Service
/** Servicio para gestionar usuarios. */
public class UsuarioService {

	private final UsuarioRepository usuarioRepository;

	/** @param usuarioRepository repositorio de usuarios. */
	public UsuarioService(UsuarioRepository usuarioRepository) { this.usuarioRepository = usuarioRepository; }

	/** @return lista de todos los usuarios. */
	public List<Usuario> listarUsuarios() {
		return usuarioRepository.findAll();
	}

	/** @param idUsuario identificador del usuario. @return usuario encontrado o null. */
	public Usuario buscarPorId(int idUsuario) {
		return usuarioRepository.findById(idUsuario).orElse(null);
	}

	/** @param usuario usuario que se guarda. @return usuario guardado. */
	public Usuario guardar(Usuario usuario) {
		return usuarioRepository.save(usuario);
	}

	/** @param idUsuario identificador del usuario que se elimina. */
	public void eliminarPorId(int idUsuario) {
		usuarioRepository.deleteById(idUsuario);
	}

	/** @param email correo del usuario. @return usuario encontrado o null. */
	public Usuario buscarPorEmail(String email) {
		return usuarioRepository.findByEmail(email);
	}
}
