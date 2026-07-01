package com.mx.Empleados.service;

import java.util.List;

import com.mx.Empleados.dominio.Empleados;

public interface IEmpleadosService {

	Empleados guardar(Empleados empleados);
	
	Empleados editar(Empleados empleados);
	
	Empleados buscar(int id);
	
	void eliminar(int id);
	
	List<Empleados> listar ();
}
