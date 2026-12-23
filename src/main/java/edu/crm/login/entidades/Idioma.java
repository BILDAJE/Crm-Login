package edu.crm.login.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "idioma")
/**
 * Representa un idioma incluido en el currículum.
 */

public class Idioma {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "id_idioma")
	private int idIdioma;
	
	@Column(name = "nombre", nullable = false, length = 100)
	private String nombre;
	
	@Column(name = "nivel", length = 50)
	private String nivel;
	
	@ManyToOne
	@JoinColumn(name = "id_curriculum", nullable = false)
	private Curriculum curriculum;
	public Idioma() {}
	public int getIdIdioma() { return idIdioma; }
	public void setIdIdioma(int idIdioma) { this.idIdioma = idIdioma; }
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }
	public String getNivel() { return nivel; }
	public void setNivel(String nivel) { this.nivel = nivel; }
	public Curriculum getCurriculum() { return curriculum; }
	public void setCurriculum(Curriculum curriculum) { this.curriculum = curriculum; }
}
