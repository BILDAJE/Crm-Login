package edu.crm.login;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
/**
 * Inicia la aplicación Spring Boot del CRM.
 */
public class Application {

	/**
	 * Arranca el contexto de la aplicación.
	 *@param args argumentos recibidos al iniciar
	 */
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
