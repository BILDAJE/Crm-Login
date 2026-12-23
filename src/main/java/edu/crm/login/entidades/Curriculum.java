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
@Table(name = "curriculum")
/**
 * Representa el currículum asociado a un alumno.
 */

public class Curriculum {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "id_curriculum")
	private int idCurriculum;
	
	@OneToOne
	@JoinColumn(name = "id_alumno", nullable = false, unique = true)
	private Alumno alumno;
	public Curriculum() {}
	public int getIdCurriculum() { return idCurriculum; }
	public void setIdCurriculum(int idCurriculum) { this.idCurriculum = idCurriculum; }
	public Alumno getAlumno() { return alumno; }
	public void setAlumno(Alumno alumno) { this.alumno = alumno; }
}
