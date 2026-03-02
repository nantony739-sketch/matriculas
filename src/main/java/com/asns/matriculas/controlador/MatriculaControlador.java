package com.asns.matriculas.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.asns.matriculas.modelo.entidad.Curso;
import com.asns.matriculas.modelo.entidad.Estudiante;
import com.asns.matriculas.modelo.entidad.Matricula;
import com.asns.matriculas.servicio.ICursoServicio;
import com.asns.matriculas.servicio.IEstudianteServicio;
import com.asns.matriculas.servicio.IMatriculaServicio;

@RestController
@RequestMapping("/api/matricula")
public class MatriculaControlador {

	@Autowired
	private IMatriculaServicio servicioMatricula;
	
	@Autowired
	private ICursoServicio servicioCurso;
	
	@Autowired
	private IEstudianteServicio servicioEstudiante;
	
	@GetMapping
	public List <Matricula> listarMatricula(){
		return servicioMatricula.listarMatricula();
	}
	
	@PostMapping
	public Matricula insertarMatricula(@RequestBody Matricula matricula) {
		
		if(matricula.getFkIdCurso() != null &&
				   matricula.getFkIdCurso().getIdCurso() > 0 &&
				   matricula.getFkIdEstudiante() != null && 
				   matricula.getFkIdEstudiante().getIdEstudiante() > 0) {
					
					Curso curso = servicioCurso.editarCurso(
							matricula.getFkIdCurso().getIdCurso());
					Estudiante estudiante = servicioEstudiante.editarEstudiante(
							matricula.getFkIdEstudiante().getIdEstudiante());
					
					if(curso != null) {
						matricula.setFkIdCurso(curso);
					}else {
						throw new RuntimeException(
								"El curso no exite");
					}
					
					if(estudiante != null) {
						matricula.setFkIdEstudiante(estudiante);
					}else {
						throw new RuntimeException(
								"El estudiante no exite");
					}
				}else {
					throw new RuntimeException(
							"Falta curso o estudiante");
				}
				return servicioMatricula.insertarMatricula(matricula);
			}
}