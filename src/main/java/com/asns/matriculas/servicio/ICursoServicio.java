package com.asns.matriculas.servicio;

import java.util.List;

import com.asns.matriculas.modelo.entidad.Curso;

public interface ICursoServicio {
	
	public Curso insertarCurso(Curso nuevoCurso);
	public Curso editarCurso(int idCurso);
	public void eliminarCurso(int idCurso);
	public List<Curso> listarCurso();	

}
