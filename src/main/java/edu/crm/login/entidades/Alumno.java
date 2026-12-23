package edu.crm.login.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "alumno")
/**
 * Representa un alumno del centro educativo.
 */

public class Alumno {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "id_alumno")
	private int idAlumno;
	
	@Column(name = "nombre", nullable = false, length = 100)
	private String nombre;
	
	@Column(name = "apellidos", nullable = false, length = 150)
	private String apellidos;
	
	@Column(name = "telefono_fijo", length = 20)
	private String telefonoFijo;
	
	@Column(name = "telefono_movil", length = 20)
	private String telefonoMovil;
	
	@Column(name = "email", length = 150)
	private String email;
	
	@Column(name = "email_secundario", length = 150)
	private String emailSecundario;
	
	@Column(name = "localidad", length = 100)
	private String localidad;
	
	@Column(name = "fotografia", length = 255)
	private String fotografia;
	
	@OneToOne
	@JoinColumn(name = "id_usuario", nullable = false, unique = true)
	private Usuario usuario;
	public Alumno() {}
	public int getIdAlumno() { return idAlumno; }
	public void setIdAlumno(int idAlumno) { this.idAlumno = idAlumno; }
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }
	public String getApellidos() { return apellidos; }
	public void setApellidos(String apellidos) { this.apellidos = apellidos; }
	public String getTelefonoFijo() { return telefonoFijo; }
	public void setTelefonoFijo(String telefonoFijo) { this.telefonoFijo = telefonoFijo; }
	public String getTelefonoMovil() { return telefonoMovil; }
	public void setTelefonoMovil(String telefonoMovil) { this.telefonoMovil = telefonoMovil; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getEmailSecundario() { return emailSecundario; }
	public void setEmailSecundario(String emailSecundario) { this.emailSecundario = emailSecundario; }
	public String getLocalidad() { return localidad; }
	public void setLocalidad(String localidad) { this.localidad = localidad; }
	public String getFotografia() { return fotografia; }
	public void setFotografia(String fotografia) { this.fotografia = fotografia; }
	public Usuario getUsuario() { return usuario; }
	public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}
