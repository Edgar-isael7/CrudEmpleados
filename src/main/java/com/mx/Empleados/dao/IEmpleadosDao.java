package com.mx.Empleados.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mx.Empleados.dominio.Empleados;

@Repository
public interface IEmpleadosDao extends CrudRepository<Empleados, Integer>{

}
