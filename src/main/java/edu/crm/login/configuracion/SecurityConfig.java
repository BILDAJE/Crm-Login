package edu.crm.login.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
/**
 * Configura la seguridad y el acceso a las vistas de la aplicación.
 */
public class SecurityConfig {

	/**
	 * Proporciona el codificador BCrypt para las contraseñas.
	 *
	 * @return codificador de contraseñas
	 */
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	/**
	 * Define las rutas públicas, el inicio de sesión y el cierre de sesión.
	 *
	 * @param http configuración HTTP de Spring Security
	 * @return cadena de filtros configurada
	 * @throws Exception si no se puede construir la configuración de seguridad
	 */
	@Bean
	public SecurityFilterChain filtroSeguridad(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(autorizaciones -> autorizaciones
				.requestMatchers("/login", "/css/**").permitAll()
				.anyRequest().authenticated())
				.formLogin(login -> login
						.loginPage("/login")
						.loginProcessingUrl("/login")
						.usernameParameter("email")
						.passwordParameter("contrasena")
						.defaultSuccessUrl("/curriculum", true)
						.permitAll())
				.logout(logout -> logout
						.logoutUrl("/logout")
						.logoutSuccessUrl("/login?logout")
						.permitAll());

		return http.build();
	}
}
