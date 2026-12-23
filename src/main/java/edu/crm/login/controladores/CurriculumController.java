package edu.crm.login.controladores;

import java.util.Collections;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import edu.crm.login.entidades.Alumno;
import edu.crm.login.entidades.Curriculum;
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
/**
 * Muestra el currículum asociado al usuario autenticado.
 */

public class CurriculumController {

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
	 * Constructor del controlador del currículum.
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
	public CurriculumController(UsuarioService usuarioService, AlumnoService alumnoService,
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
	 * Redirige la ruta inicial al currículum.
	 * @return redirección a la vista de currículum
	 */

	@GetMapping("/")
	public String inicio() {
		return "redirect:/curriculum";
	}

	/**
	 * Carga en el modelo los datos y apartados del currículum del usuario actual.
	 *
	 * @param authentication usuario autenticado
	 * @param model modelo enviado a Thymeleaf
	 * @return nombre de la plantilla de currículum
	 */

	@GetMapping("/curriculum")
	public String mostrarCurriculum(Authentication authentication, Model model) {
		Usuario usuario = usuarioService.buscarPorEmail(authentication.getName());
		Alumno alumno = alumnoService.buscarPorUsuario(usuario);
		Curriculum curriculum = alumno == null ? null : curriculumService.buscarPorAlumno(alumno);

		model.addAttribute("alumno", alumno);
		model.addAttribute("curriculum", curriculum);

		if (curriculum == null) {
			model.addAttribute("sinCurriculum", true);
			model.addAttribute("experiencias", Collections.emptyList());
			model.addAttribute("formaciones", Collections.emptyList());
			model.addAttribute("aptitudes", Collections.emptyList());
			model.addAttribute("tecnologias", Collections.emptyList());
			model.addAttribute("idiomas", Collections.emptyList());
			model.addAttribute("otrosDatos", Collections.emptyList());
			return "curriculum";
		}

		model.addAttribute("experiencias", experienciaService.listarPorCurriculum(curriculum));
		model.addAttribute("formaciones", formacionService.listarPorCurriculum(curriculum));
		model.addAttribute("aptitudes", aptitudService.listarPorCurriculum(curriculum));
		model.addAttribute("tecnologias", tecnologiaService.listarPorCurriculum(curriculum));
		model.addAttribute("idiomas", idiomaService.listarPorCurriculum(curriculum));
		model.addAttribute("otrosDatos", otroDatoService.listarPorCurriculum(curriculum));

		return "curriculum";
	}
}
