package com.asns.matriculas.servicio.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.asns.matriculas.repositorio.IMatriculaRepositorio;
import com.asns.matriculas.servicio.IMatriculaServicio;
import com.asns.matriculas.modelo.entidad.Matricula;

@Service
@Component

public class MatriculaServicioImpl implements IMatriculaServicio{
	
	@Autowired
	public IMatriculaRepositorio repositorioMatricula;

	@Override
	public Matricula insertarMatricula(Matricula nuevaMatricula) {
		// TODO Auto-generated method stub
		return repositorioMatricula.save(nuevaMatricula);
	}

	@Override
	public Matricula editarMatricula(int idMatricula) {
		// TODO Auto-generated method stub
		return repositorioMatricula.findById(idMatricula).get();
	}

	@Override
	public void eliminarMatricula(int idMatricula) {
		// TODO Auto-generated method stub
		repositorioMatricula.delete(editarMatricula(idMatricula));
		
	}

	@Override
	public List<Matricula> listarMatricula() {
		// TODO Auto-generated method stub
		return repositorioMatricula.findAll();
	}

}
