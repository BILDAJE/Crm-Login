package edu.crm.login.entidades;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "formacion")
/**
 * Representa una formación académica del currículum.
 */

public class Formacion {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "id_formacion")
	private int idFormacion;
	
	@Column(name = "titulo", nullable = false, length = 150)
	private String titulo;
	
	@Column(name = "centro", length = 150)
	private String centro;
	
	@Column(name = "fecha_inicio")
	private LocalDate fechaInicio;
	
	@Column(name = "fecha_fin")
	private LocalDate fechaFin;
	
	@ManyToOne
	@JoinColumn(name = "id_curriculum", nullable = false)
	private Curriculum curriculum;
	public Formacion() {}
	public int getIdFormacion() { return idFormacion; }
	public void setIdFormacion(int idFormacion) { this.idFormacion = idFormacion; }
	public String getTitulo() { return titulo; }
	public void setTitulo(String titulo) { this.titulo = titulo; }
	public String getCentro() { return centro; }
	public void setCentro(String centro) { this.centro = centro; }
	public LocalDate getFechaInicio() { return fechaInicio; }
	public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
	public LocalDate getFechaFin() { return fechaFin; }
	public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
	public Curriculum getCurriculum() { return curriculum; }
	public void setCurriculum(Curriculum curriculum) { this.curriculum = curriculum; }
}
