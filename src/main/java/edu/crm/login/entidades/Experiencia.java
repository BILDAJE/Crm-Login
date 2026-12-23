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
@Table(name = "experiencia")
/**
 * Representa una experiencia laboral del currículum.
 */

public class Experiencia {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "id_experiencia")
	private int idExperiencia;
	
	@Column(name = "empresa_puesto", nullable = false, length = 150)
	private String empresaPuesto;
	
	@Column(name = "descripcion", columnDefinition = "TEXT")
	private String descripcion;
	
	@Column(name = "fecha_inicio")
	private LocalDate fechaInicio;
	
	@Column(name = "fecha_fin")
	private LocalDate fechaFin;
	
	@ManyToOne
	@JoinColumn(name = "id_curriculum", nullable = false)
	private Curriculum curriculum;
	public Experiencia() {}
	public int getIdExperiencia() { return idExperiencia; }
	public void setIdExperiencia(int idExperiencia) { this.idExperiencia = idExperiencia; }
	public String getEmpresaPuesto() { return empresaPuesto; }
	public void setEmpresaPuesto(String empresaPuesto) { this.empresaPuesto = empresaPuesto; }
	public String getDescripcion() { return descripcion; }
	public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
	public LocalDate getFechaInicio() { return fechaInicio; }
	public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
	public LocalDate getFechaFin() { return fechaFin; }
	public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
	public Curriculum getCurriculum() { return curriculum; }
	public void setCurriculum(Curriculum curriculum) { this.curriculum = curriculum; }
}
