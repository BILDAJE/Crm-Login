package edu.crm.login.configuracion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import edu.crm.login.entidades.Alumno;
import edu.crm.login.entidades.Curriculum;
import edu.crm.login.entidades.Usuario;
import edu.crm.login.servicios.AlumnoService;
import edu.crm.login.servicios.CurriculumService;
import edu.crm.login.servicios.UsuarioService;

/**
 * Crea el primer usuario y su currículum únicamente cuando se proporcionan las
 * variables de entorno necesarias y todavía no existe ese correo electrónico.
 */

@Component
public class UsuarioInicializador implements CommandLineRunner {

	private final UsuarioService usuarioService;
	private final AlumnoService alumnoService;
	private final CurriculumService curriculumService;
	private final PasswordEncoder passwordEncoder;
	private final String emailInicial;
	private final String contrasenaInicial;
	private final String nombreInicial;
	private final String apellidosInicial;
	private final String telefonoFijoInicial;
	private final String telefonoMovilInicial;
	private final String localidadInicial;

	/**
	 * Crea el inicializador con los servicios y variables de entorno necesarios.
	 *
	 * @param usuarioService servicio de usuarios
	 * @param alumnoService servicio de alumnos
	 * @param curriculumService servicio de currículums
	 * @param passwordEncoder codificador BCrypt
	 * @param emailInicial correo del usuario inicial
	 * @param contrasenaInicial contraseña inicial sin codificar
	 * @param nombreInicial nombre del alumno
	 * @param apellidosInicial apellidos del alumno
	 * @param telefonoFijoInicial teléfono fijo opcional
	 * @param telefonoMovilInicial teléfono móvil opcional
	 * @param localidadInicial localidad opcional
	 */

	public UsuarioInicializador(UsuarioService usuarioService, AlumnoService alumnoService,
			CurriculumService curriculumService, PasswordEncoder passwordEncoder,
			@Value("${APP_INITIAL_EMAIL:}") String emailInicial,
			@Value("${APP_INITIAL_PASSWORD:}") String contrasenaInicial,
			@Value("${APP_INITIAL_NOMBRE:}") String nombreInicial,
			@Value("${APP_INITIAL_APELLIDOS:}") String apellidosInicial,
			@Value("${APP_INITIAL_TELEFONO_FIJO:}") String telefonoFijoInicial,
			@Value("${APP_INITIAL_TELEFONO_MOVIL:}") String telefonoMovilInicial,
			@Value("${APP_INITIAL_LOCALIDAD:}") String localidadInicial) {
		this.usuarioService = usuarioService;
		this.alumnoService = alumnoService;
		this.curriculumService = curriculumService;
		this.passwordEncoder = passwordEncoder;
		this.emailInicial = emailInicial;
		this.contrasenaInicial = contrasenaInicial;
		this.nombreInicial = nombreInicial;
		this.apellidosInicial = apellidosInicial;
		this.telefonoFijoInicial = telefonoFijoInicial;
		this.telefonoMovilInicial = telefonoMovilInicial;
		this.localidadInicial = localidadInicial;
	}

	/**
	 * Crea el usuario inicial y sus relaciones si el correo todavía no existe.
	 * @param args argumentos de inicio no utilizados
	 */

	@Override
	@Transactional
	public void run(String... args) {
		if (!datosInicialesCompletos()) {
			return;
		}

		if (usuarioService.buscarPorEmail(emailInicial.trim()) != null) {
			return;
		}

		Usuario usuario = new Usuario();
		usuario.setEmail(emailInicial.trim());
		usuario.setContrasena(passwordEncoder.encode(contrasenaInicial));
		usuario = usuarioService.guardar(usuario);

		Alumno alumno = new Alumno();
		alumno.setNombre(nombreInicial.trim());
		alumno.setApellidos(apellidosInicial.trim());
		alumno.setEmail(usuario.getEmail());
		if (!telefonoFijoInicial.isBlank()) {
			alumno.setTelefonoFijo(telefonoFijoInicial.trim());
		}
		if (!telefonoMovilInicial.isBlank()) {
			alumno.setTelefonoMovil(telefonoMovilInicial.trim());
		}
		if (!localidadInicial.isBlank()) {
			alumno.setLocalidad(localidadInicial.trim());
		}
		alumno.setUsuario(usuario);
		alumno = alumnoService.guardar(alumno);

		Curriculum curriculum = new Curriculum();
		curriculum.setAlumno(alumno);
		curriculumService.guardar(curriculum);
	}

	/**
	 * Comprueba que se han indicado los datos obligatorios de inicialización.
	 * @return true si se puede crear el usuario inicial
	 */

	private boolean datosInicialesCompletos() {
		return !emailInicial.isBlank() && !contrasenaInicial.isBlank()
				&& !nombreInicial.isBlank() && !apellidosInicial.isBlank();
	}
}
