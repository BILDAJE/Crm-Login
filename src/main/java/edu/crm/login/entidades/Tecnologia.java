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
@Table(name = "tecnologia")
/**
 * Representa una tecnología y su nivel de conocimiento.
 */

public class Tecnologia {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "id_tecnologia")
	private int idTecnologia;
	
	@Column(name = "nombre", nullable = false, length = 100)
	private String nombre;
	
	@Column(name = "nivel", length = 50)
	private String nivel;
	
	@ManyToOne
	@JoinColumn(name = "id_curriculum", nullable = false)
	private Curriculum curriculum;
	public Tecnologia() {}
	public int getIdTecnologia() { return idTecnologia; }
	public void setIdTecnologia(int idTecnologia) { this.idTecnologia = idTecnologia; }
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }
	public String getNivel() { return nivel; }
	public void setNivel(String nivel) { this.nivel = nivel; }
	public Curriculum getCurriculum() { return curriculum; }
	public void setCurriculum(Curriculum curriculum) { this.curriculum = curriculum; }
}
