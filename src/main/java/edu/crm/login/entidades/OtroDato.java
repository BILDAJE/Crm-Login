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
@Table(name = "otro_dato")
/**
 * Representa información adicional del currículum.
 */

public class OtroDato {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "id_otro_dato")
	private int idOtroDato;
	
	@Column(name = "dato", nullable = false, length = 150)
	private String dato;
	
	@Column(name = "informacion", columnDefinition = "TEXT")
	private String informacion;
	
	@ManyToOne
	@JoinColumn(name = "id_curriculum", nullable = false)
	private Curriculum curriculum;
	public OtroDato() {}
	public int getIdOtroDato() { return idOtroDato; }
	public void setIdOtroDato(int idOtroDato) { this.idOtroDato = idOtroDato; }
	public String getDato() { return dato; }
	public void setDato(String dato) { this.dato = dato; }
	public String getInformacion() { return informacion; }
	public void setInformacion(String informacion) { this.informacion = informacion; }
	public Curriculum getCurriculum() { return curriculum; }
	public void setCurriculum(Curriculum curriculum) { this.curriculum = curriculum; }
}
