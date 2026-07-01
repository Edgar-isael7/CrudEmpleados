package com.mx.Empleados.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Empleados.dominio.Empleados;
import com.mx.Empleados.service.EmpleadosService;

@RestController // Convierte la clase a un controlador de tipo REST
@RequestMapping(path = "/api/Empleados")//Definimos la ruta de acceso 
public class EmpleadosController {

	@Autowired
	private EmpleadosService service;
	
	@GetMapping(value = "listar")
	public List<Empleados> listar(){
		return service.listar();
	}
	
	@PostMapping(value = "guardar")
	public Empleados guardar(@RequestBody Empleados empleados) {
		return service.guardar(empleados);
	}
	
	@PutMapping(value = "editar")
	public Empleados editar(@RequestBody Empleados empleados) {
		return service.editar(empleados);
	}
	
	@GetMapping(value = "buscar/{id}")
	public Empleados buscar(@PathVariable int id) {
		return service.buscar(id);
	}
	
	@DeleteMapping(value = "eliminar/{id}")
	public void eliminar(@PathVariable int id) {
		 service.eliminar(id);
	}
}
