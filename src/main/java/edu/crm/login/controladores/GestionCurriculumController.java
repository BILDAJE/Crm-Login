package edu.crm.login.controladores;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import edu.crm.login.entidades.Alumno;
import edu.crm.login.entidades.Aptitud;
import edu.crm.login.entidades.Curriculum;
import edu.crm.login.entidades.Experiencia;
import edu.crm.login.entidades.Formacion;
import edu.crm.login.entidades.Idioma;
import edu.crm.login.entidades.OtroDato;
import edu.crm.login.entidades.Tecnologia;
import edu.crm.login.entidades.Usuario;
import edu.crm.login.servicios.AlumnoService;
import edu.crm.login.servicios.AptitudService;
import edu.crm.login.servicios.CurriculumService;
import edu.crm.login.servicios.ExperienciaService;
import edu.crm.login.servicios.FormacionService;
import edu.crm.login.servicios.IdiomaService;
import edu.crm.login.servicios.OtroDatoService;
import edu.crm.login.servicios.TecnologiaService;
import edu.crm.login.servicios.UsuarioService;

@Controller
@RequestMapping("/curriculum")

/**
 * Gestiona las operaciones de edición del currículum del usuario autenticado.
 */

public class GestionCurriculumController {

	private final UsuarioService usuarioService;
	private final AlumnoService alumnoService;
	private final CurriculumService curriculumService;
	private final ExperienciaService experienciaService;
	private final FormacionService formacionService;
	private final AptitudService aptitudService;
	private final TecnologiaService tecnologiaService;
	private final IdiomaService idiomaService;
	private final OtroDatoService otroDatoService;

	/**
	 * Constructor del controlador de gestión del currículum.
	 *
	 * @param usuarioService servicio de usuarios
	 * @param alumnoService servicio de alumnos
	 * @param curriculumService servicio de currículums
	 * @param experienciaService servicio de experiencias
	 * @param formacionService servicio de formaciones
	 * @param aptitudService servicio de habilidades
	 * @param tecnologiaService servicio de tecnologías
	 * @param idiomaService servicio de idiomas
	 * @param otroDatoService servicio de datos adicionales
	 */
	public GestionCurriculumController(UsuarioService usuarioService, AlumnoService alumnoService,
			CurriculumService curriculumService, ExperienciaService experienciaService,
			FormacionService formacionService, AptitudService aptitudService,
			TecnologiaService tecnologiaService, IdiomaService idiomaService,
			OtroDatoService otroDatoService) {
		this.usuarioService = usuarioService;
		this.alumnoService = alumnoService;
		this.curriculumService = curriculumService;
		this.experienciaService = experienciaService;
		this.formacionService = formacionService;
		this.aptitudService = aptitudService;
		this.tecnologiaService = tecnologiaService;
		this.idiomaService = idiomaService;
		this.otroDatoService = otroDatoService;
	}

	/**
	 * Obtiene el currículum del usuario autenticado.
	 *
	 * @param authentication usuario autenticado
	 * @return currículum asociado o null si no existe
	 */

	private Curriculum obtenerCurriculum(Authentication authentication) {
		Usuario usuario = usuarioService.buscarPorEmail(authentication.getName());
		Alumno alumno = alumnoService.buscarPorUsuario(usuario);

		if (alumno == null) {
			return null;
		}

		return curriculumService.buscarPorAlumno(alumno);
	}

	/**
	 * Comprueba que un registro pertenece al currículum del usuario.
	 *
	 * @param curriculumRegistro currículum del registro solicitado
	 * @param curriculumUsuario currículum del usuario autenticado
	 * @return true si ambos currículums coinciden
	 */

	private boolean perteneceAlCurriculum(Curriculum curriculumRegistro, Curriculum curriculumUsuario) {
		return curriculumRegistro != null && curriculumUsuario != null
				&& curriculumRegistro.getIdCurriculum() == curriculumUsuario.getIdCurriculum();
	}

	/**
	 * Prepara el modelo común de los formularios de apartados.
	 *
	 * @param model modelo de la vista
	 * @param tipo tipo de apartado
	 * @param titulo título mostrado en el formulario
	 * @param apartado registro que se edita o crea
	 * @return nombre de la plantilla de formulario
	 */

	private String mostrarFormulario(Model model, String tipo, String titulo, Object apartado) {
		model.addAttribute("tipo", tipo);
		model.addAttribute("titulo", titulo);
		model.addAttribute("apartado", apartado);
		return "formulario-apartado";
	}

	/**
	 * Valida un año opcional de cuatro cifras.
	 *
	 * @param anio texto introducido por el usuario
	 * @return true si está vacío o representa un año válido
	 */

	private boolean anioValido(String anio) {
		if (anio == null || anio.isBlank()) {
			return true;
		}
		if (!anio.matches("\\d{4}")) {
			return false;
		}
		try {
			LocalDate.of(Integer.parseInt(anio), 1, 1);
			return true;
		} catch (RuntimeException e) {
			return false;
		}
	}

	/**
	 * Convierte un año opcional en la fecha de su primer día.
	 *
	 * @param anio año introducido
	 * @return fecha creada o null si no se indicó año
	 */

	private LocalDate convertirAnio(String anio) {
		if (anio == null || anio.isBlank()) {
			return null;
		}
		return LocalDate.of(Integer.parseInt(anio), 1, 1);
	}

	/**
	 * Valida un mes y año opcionales con formato MM/AAAA.
	 *
	 * @param mesAnio texto introducido por el usuario
	 * @return true si está vacío o representa un mes válido
	 */

	private boolean mesAnioValido(String mesAnio) {
		if (mesAnio == null || mesAnio.isBlank()) {
			return true;
		}
		if (!mesAnio.matches("(0[1-9]|1[0-2])/\\d{4}")) {
			return false;
		}
		try {
			int mes = Integer.parseInt(mesAnio.substring(0, 2));
			int anio = Integer.parseInt(mesAnio.substring(3));
			LocalDate.of(anio, mes, 1);
			return true;
		} catch (RuntimeException e) {
			return false;
		}
	}

	/**
	 * Convierte un mes y año en el primer día del mes.
	 *
	 * @param mesAnio mes y año con formato MM/AAAA
	 * @return fecha creada o null si no se indicó fecha
	 */

	private LocalDate convertirMesAnio(String mesAnio) {
		if (mesAnio == null || mesAnio.isBlank()) {
			return null;
		}
		int mes = Integer.parseInt(mesAnio.substring(0, 2));
		int anio = Integer.parseInt(mesAnio.substring(3));
		return LocalDate.of(anio, mes, 1);
	}

	/**
	 * Obtiene el alumno asociado al usuario autenticado.
	 *
	 * @param authentication usuario autenticado
	 * @return alumno encontrado o null si no existe
	 */

	private Alumno obtenerAlumno(Authentication authentication) {
		Usuario usuario = usuarioService.buscarPorEmail(authentication.getName());
		return alumnoService.buscarPorUsuario(usuario);
	}

	/**
	 * Guarda la fotografía seleccionada por el alumno actual.
	 *
	 * @param fotografia archivo de imagen recibido
	 * @param authentication usuario autenticado
	 * @param atributosRedireccion mensajes para la redirección
	 * @return redirección al currículum
	 */

	@PostMapping("/fotografia")
	public String guardarFotografia(@RequestParam("fotografia") MultipartFile fotografia, Authentication authentication,
			RedirectAttributes atributosRedireccion) {
		Alumno alumno = obtenerAlumno(authentication);
		if (alumno == null || fotografia.isEmpty() || fotografia.getContentType() == null
				|| !fotografia.getContentType().startsWith("image/")) {
			atributosRedireccion.addFlashAttribute("errorFotografia", "Selecciona una imagen válida.");
			return "redirect:/curriculum";
		}

		String extension = ".jpg";
		String nombreOriginal = fotografia.getOriginalFilename();
		if (nombreOriginal != null && nombreOriginal.lastIndexOf('.') >= 0) {
			extension = nombreOriginal.substring(nombreOriginal.lastIndexOf('.'));
		}

		try {
			Path directorio = Paths.get("uploads").toAbsolutePath().normalize();
			Files.createDirectories(directorio);
			String nombreArchivo = "alumno-" + alumno.getIdAlumno() + extension;
			fotografia.transferTo(directorio.resolve(nombreArchivo));
			alumno.setFotografia(nombreArchivo);
			alumnoService.guardar(alumno);
		} catch (IOException e) {
			atributosRedireccion.addFlashAttribute("errorFotografia", "No se ha podido guardar la fotografía.");
		}
		return "redirect:/curriculum";
	}

	/**
	 * Informa cuando una fotografía supera el tamaño permitido.
	 *
	 * @param atributosRedireccion mensajes para la redirección
	 * @return redirección al currículum
	 */

	@ExceptionHandler(MaxUploadSizeExceededException.class)
	public String manejarTamanoExcedido(RedirectAttributes atributosRedireccion) {
		atributosRedireccion.addFlashAttribute("errorFotografia", "La fotografía no puede superar 5 MB.");
		return "redirect:/curriculum";
	}

	/**
	 * Devuelve la fotografía del alumno autenticado.
	 *
	 * @param authentication usuario autenticado
	 * @return imagen almacenada o respuesta 404 si no existe
	 * @throws IOException si no se puede leer la fotografía
	 */

	@GetMapping("/fotografia")
	public ResponseEntity<ByteArrayResource> mostrarFotografia(Authentication authentication) throws IOException {
		Alumno alumno = obtenerAlumno(authentication);
		if (alumno == null || alumno.getFotografia() == null) {
			return ResponseEntity.notFound().build();
		}

		Path ruta = Paths.get("uploads").toAbsolutePath().normalize().resolve(alumno.getFotografia()).normalize();
		if (!Files.exists(ruta)) {
			return ResponseEntity.notFound().build();
		}

		String tipo = Files.probeContentType(ruta);
		MediaType mediaType = tipo == null ? MediaType.APPLICATION_OCTET_STREAM : MediaType.parseMediaType(tipo);
		return ResponseEntity.ok().contentType(mediaType).body(new ByteArrayResource(Files.readAllBytes(ruta)));
	}

	/** Muestra el formulario para crear una experiencia. */

	@GetMapping("/experiencias/nueva")
	public String nuevaExperiencia(Authentication authentication, Model model) {
		if (obtenerCurriculum(authentication) == null) {
			return "redirect:/curriculum";
		}
		return mostrarFormulario(model, "experiencia", "Añadir experiencia", new Experiencia());
	}

	/** Muestra el formulario para editar una experiencia propia. */

	@GetMapping("/experiencias/{id}/editar")
	public String editarExperiencia(@PathVariable int id, Authentication authentication, Model model) {
		Experiencia experiencia = experienciaService.buscarPorId(id);
		if (experiencia == null || !perteneceAlCurriculum(experiencia.getCurriculum(), obtenerCurriculum(authentication))) {
			return "redirect:/curriculum";
		}
		return mostrarFormulario(model, "experiencia", "Editar experiencia", experiencia);
	}

	/** Guarda una experiencia tras validar su pertenencia y sus fechas. */

	@PostMapping("/experiencias/guardar")
	public String guardarExperiencia(@ModelAttribute Experiencia experiencia,
			@RequestParam(required = false) String fechaInicioMesAnio,
			@RequestParam(required = false) String fechaFinMesAnio, Authentication authentication) {
		Curriculum curriculum = obtenerCurriculum(authentication);
		if (curriculum == null || !mesAnioValido(fechaInicioMesAnio) || !mesAnioValido(fechaFinMesAnio)) {
			return "redirect:/curriculum";
		}
		if (experiencia.getIdExperiencia() != 0) {
			Experiencia anterior = experienciaService.buscarPorId(experiencia.getIdExperiencia());
			if (anterior == null || !perteneceAlCurriculum(anterior.getCurriculum(), curriculum)) {
				return "redirect:/curriculum";
			}
		}
		experiencia.setFechaInicio(convertirMesAnio(fechaInicioMesAnio));
		experiencia.setFechaFin(convertirMesAnio(fechaFinMesAnio));
		experiencia.setCurriculum(curriculum);
		experienciaService.guardar(experiencia);
		return "redirect:/curriculum";
	}

	/** Elimina una experiencia si pertenece al usuario actual. */

	@PostMapping("/experiencias/{id}/eliminar")
	public String eliminarExperiencia(@PathVariable int id, Authentication authentication) {
		Experiencia experiencia = experienciaService.buscarPorId(id);
		if (experiencia != null && perteneceAlCurriculum(experiencia.getCurriculum(), obtenerCurriculum(authentication))) {
			experienciaService.eliminarPorId(id);
		}
		return "redirect:/curriculum";
	}

	/** Muestra el formulario para crear una formación. */

	@GetMapping("/formaciones/nueva")
	public String nuevaFormacion(Authentication authentication, Model model) {
		if (obtenerCurriculum(authentication) == null) {
			return "redirect:/curriculum";
		}
		return mostrarFormulario(model, "formacion", "Añadir formación", new Formacion());
	}

	/** Muestra el formulario para editar una formación propia. */

	@GetMapping("/formaciones/{id}/editar")
	public String editarFormacion(@PathVariable int id, Authentication authentication, Model model) {
		Formacion formacion = formacionService.buscarPorId(id);
		if (formacion == null || !perteneceAlCurriculum(formacion.getCurriculum(), obtenerCurriculum(authentication))) {
			return "redirect:/curriculum";
		}
		return mostrarFormulario(model, "formacion", "Editar formación", formacion);
	}

	/** Guarda una formación tras validar su pertenencia y sus años. */

	@PostMapping("/formaciones/guardar")
	public String guardarFormacion(@ModelAttribute Formacion formacion,
			@RequestParam(required = false) String fechaInicioYear,
			@RequestParam(required = false) String fechaFinYear, Authentication authentication) {
		Curriculum curriculum = obtenerCurriculum(authentication);
		if (curriculum == null || !anioValido(fechaInicioYear) || !anioValido(fechaFinYear)) {
			return "redirect:/curriculum";
		}
		if (formacion.getIdFormacion() != 0) {
			Formacion anterior = formacionService.buscarPorId(formacion.getIdFormacion());
			if (anterior == null || !perteneceAlCurriculum(anterior.getCurriculum(), curriculum)) {
				return "redirect:/curriculum";
			}
		}
		formacion.setFechaInicio(convertirAnio(fechaInicioYear));
		formacion.setFechaFin(convertirAnio(fechaFinYear));
		formacion.setCurriculum(curriculum);
		formacionService.guardar(formacion);
		return "redirect:/curriculum";
	}

	/** Elimina una formación si pertenece al usuario actual. */

	@PostMapping("/formaciones/{id}/eliminar")
	public String eliminarFormacion(@PathVariable int id, Authentication authentication) {
		Formacion formacion = formacionService.buscarPorId(id);
		if (formacion != null && perteneceAlCurriculum(formacion.getCurriculum(), obtenerCurriculum(authentication))) {
			formacionService.eliminarPorId(id);
		}
		return "redirect:/curriculum";
	}

	/** Muestra el formulario para crear una habilidad. */

	@GetMapping("/aptitudes/nueva")
	public String nuevaAptitud(Authentication authentication, Model model) {
		if (obtenerCurriculum(authentication) == null) {
			return "redirect:/curriculum";
		}
		return mostrarFormulario(model, "aptitud", "Añadir habilidad", new Aptitud());
	}

	/** Muestra el formulario para editar una habilidad propia. */

	@GetMapping("/aptitudes/{id}/editar")
	public String editarAptitud(@PathVariable int id, Authentication authentication, Model model) {
		Aptitud aptitud = aptitudService.buscarPorId(id);
		if (aptitud == null || !perteneceAlCurriculum(aptitud.getCurriculum(), obtenerCurriculum(authentication))) {
			return "redirect:/curriculum";
		}
		return mostrarFormulario(model, "aptitud", "Editar habilidad", aptitud);
	}

	/** Guarda una habilidad asociada al currículum actual. */

	@PostMapping("/aptitudes/guardar")
	public String guardarAptitud(@ModelAttribute Aptitud aptitud, Authentication authentication) {
		Curriculum curriculum = obtenerCurriculum(authentication);
		if (curriculum == null) {
			return "redirect:/curriculum";
		}
		if (aptitud.getIdAptitud() != 0) {
			Aptitud anterior = aptitudService.buscarPorId(aptitud.getIdAptitud());
			if (anterior == null || !perteneceAlCurriculum(anterior.getCurriculum(), curriculum)) {
				return "redirect:/curriculum";
			}
		}
		aptitud.setCurriculum(curriculum);
		aptitudService.guardar(aptitud);
		return "redirect:/curriculum";
	}

	/** Elimina una habilidad si pertenece al usuario actual. */

	@PostMapping("/aptitudes/{id}/eliminar")
	public String eliminarAptitud(@PathVariable int id, Authentication authentication) {
		Aptitud aptitud = aptitudService.buscarPorId(id);
		if (aptitud != null && perteneceAlCurriculum(aptitud.getCurriculum(), obtenerCurriculum(authentication))) {
			aptitudService.eliminarPorId(id);
		}
		return "redirect:/curriculum";
	}

	/** Muestra el formulario para crear una tecnología. */

	@GetMapping("/tecnologias/nueva")
	public String nuevaTecnologia(Authentication authentication, Model model) {
		if (obtenerCurriculum(authentication) == null) {
			return "redirect:/curriculum";
		}
		return mostrarFormulario(model, "tecnologia", "Añadir tecnología", new Tecnologia());
	}

	/** Muestra el formulario para editar una tecnología propia. */

	@GetMapping("/tecnologias/{id}/editar")
	public String editarTecnologia(@PathVariable int id, Authentication authentication, Model model) {
		Tecnologia tecnologia = tecnologiaService.buscarPorId(id);
		if (tecnologia == null || !perteneceAlCurriculum(tecnologia.getCurriculum(), obtenerCurriculum(authentication))) {
			return "redirect:/curriculum";
		}
		return mostrarFormulario(model, "tecnologia", "Editar tecnología", tecnologia);
	}

	/** Guarda una tecnología asociada al currículum actual. */

	@PostMapping("/tecnologias/guardar")
	public String guardarTecnologia(@ModelAttribute Tecnologia tecnologia, Authentication authentication) {
		Curriculum curriculum = obtenerCurriculum(authentication);
		if (curriculum == null) {
			return "redirect:/curriculum";
		}
		if (tecnologia.getIdTecnologia() != 0) {
			Tecnologia anterior = tecnologiaService.buscarPorId(tecnologia.getIdTecnologia());
			if (anterior == null || !perteneceAlCurriculum(anterior.getCurriculum(), curriculum)) {
				return "redirect:/curriculum";
			}
		}
		tecnologia.setCurriculum(curriculum);
		tecnologiaService.guardar(tecnologia);
		return "redirect:/curriculum";
	}

	/** Elimina una tecnología si pertenece al usuario actual. */

	@PostMapping("/tecnologias/{id}/eliminar")
	public String eliminarTecnologia(@PathVariable int id, Authentication authentication) {
		Tecnologia tecnologia = tecnologiaService.buscarPorId(id);
		if (tecnologia != null && perteneceAlCurriculum(tecnologia.getCurriculum(), obtenerCurriculum(authentication))) {
			tecnologiaService.eliminarPorId(id);
		}
		return "redirect:/curriculum";
	}

	/** Muestra el formulario para crear un idioma. */

	@GetMapping("/idiomas/nueva")
	public String nuevoIdioma(Authentication authentication, Model model) {
		if (obtenerCurriculum(authentication) == null) {
			return "redirect:/curriculum";
		}
		return mostrarFormulario(model, "idioma", "Añadir idioma", new Idioma());
	}

	/** Muestra el formulario para editar un idioma propio. */

	@GetMapping("/idiomas/{id}/editar")
	public String editarIdioma(@PathVariable int id, Authentication authentication, Model model) {
		Idioma idioma = idiomaService.buscarPorId(id);
		if (idioma == null || !perteneceAlCurriculum(idioma.getCurriculum(), obtenerCurriculum(authentication))) {
			return "redirect:/curriculum";
		}
		return mostrarFormulario(model, "idioma", "Editar idioma", idioma);
	}

	/** Guarda un idioma asociado al currículum actual. */

	@PostMapping("/idiomas/guardar")
	public String guardarIdioma(@ModelAttribute Idioma idioma, Authentication authentication) {
		Curriculum curriculum = obtenerCurriculum(authentication);
		if (curriculum == null) {
			return "redirect:/curriculum";
		}
		if (idioma.getIdIdioma() != 0) {
			Idioma anterior = idiomaService.buscarPorId(idioma.getIdIdioma());
			if (anterior == null || !perteneceAlCurriculum(anterior.getCurriculum(), curriculum)) {
				return "redirect:/curriculum";
			}
		}
		idioma.setCurriculum(curriculum);
		idiomaService.guardar(idioma);
		return "redirect:/curriculum";
	}

	/** Elimina un idioma si pertenece al usuario actual. */

	@PostMapping("/idiomas/{id}/eliminar")
	public String eliminarIdioma(@PathVariable int id, Authentication authentication) {
		Idioma idioma = idiomaService.buscarPorId(id);
		if (idioma != null && perteneceAlCurriculum(idioma.getCurriculum(), obtenerCurriculum(authentication))) {
			idiomaService.eliminarPorId(id);
		}
		return "redirect:/curriculum";
	}

	/** Muestra el formulario para crear un dato adicional. */

	@GetMapping("/otros-datos/nuevo")
	public String nuevoOtroDato(Authentication authentication, Model model) {
		if (obtenerCurriculum(authentication) == null) {
			return "redirect:/curriculum";
		}
		return mostrarFormulario(model, "otroDato", "Añadir otro dato", new OtroDato());
	}

	/** Muestra el formulario para editar un dato adicional propio. */

	@GetMapping("/otros-datos/{id}/editar")
	public String editarOtroDato(@PathVariable int id, Authentication authentication, Model model) {
		OtroDato otroDato = otroDatoService.buscarPorId(id);
		if (otroDato == null || !perteneceAlCurriculum(otroDato.getCurriculum(), obtenerCurriculum(authentication))) {
			return "redirect:/curriculum";
		}
		return mostrarFormulario(model, "otroDato", "Editar otro dato", otroDato);
	}

	/** Guarda un dato adicional asociado al currículum actual. */

	@PostMapping("/otros-datos/guardar")
	public String guardarOtroDato(@ModelAttribute OtroDato otroDato, Authentication authentication) {
		Curriculum curriculum = obtenerCurriculum(authentication);
		if (curriculum == null) {
			return "redirect:/curriculum";
		}
		if (otroDato.getIdOtroDato() != 0) {
			OtroDato anterior = otroDatoService.buscarPorId(otroDato.getIdOtroDato());
			if (anterior == null || !perteneceAlCurriculum(anterior.getCurriculum(), curriculum)) {
				return "redirect:/curriculum";
			}
		}
		otroDato.setCurriculum(curriculum);
		otroDatoService.guardar(otroDato);
		return "redirect:/curriculum";
	}

	/** Elimina un dato adicional si pertenece al usuario actual. */
	
	@PostMapping("/otros-datos/{id}/eliminar")
	public String eliminarOtroDato(@PathVariable int id, Authentication authentication) {
		OtroDato otroDato = otroDatoService.buscarPorId(id);
		if (otroDato != null && perteneceAlCurriculum(otroDato.getCurriculum(), obtenerCurriculum(authentication))) {
			otroDatoService.eliminarPorId(id);
		}
		return "redirect:/curriculum";
	}
}
