package com.asns.matriculas.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.asns.matriculas.modelo.entidad.Curso;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/curso")
public class CursoControlador {

	@Autowired
	private com.asns.matriculas.servicio.ICursoServicio servicioCurso;
	
	@GetMapping
	public List <Curso> listarCurso(){
		return servicioCurso.listarCurso();
	}
	
	@PostMapping
	public Curso crearCurso(@RequestBody Curso curso) {
		return servicioCurso.insertarCurso(curso);		
	}	
	
	@GetMapping("/{id}")
	public Curso editarCurso(@PathVariable int id) {
		return servicioCurso.editarCurso(id);				
	}
	
	@DeleteMapping("/{id}")
	public void eliminarCurso(@PathVariable int id) {
		servicioCurso.eliminarCurso(id);
		
	}
	
}

