package edu.crm.login.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
/**
 * Gestiona la visualización del formulario de inicio de sesión.
 */

public class LoginController {

	/**
	 * Muestra la vista de acceso.
	 *@return nombre de la plantilla de inicio de sesión
	 */

	@GetMapping("/login")
	public String mostrarLogin() {
		return "login";
	}
}
