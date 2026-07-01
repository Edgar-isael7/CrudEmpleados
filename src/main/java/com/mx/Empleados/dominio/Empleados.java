package com.mx.Empleados.dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // esto va indicar que la clase va a representar una tabla en la base de datos
@Table(name ="EMPLEADOS_BD")//Especificamos el nombre de la ruta este nombre sera el mismo que en nuesta BD
public class Empleados {
	
		@Id //Indicamos que ID sera PRIMARY KEY
		@Column(name = "ID_NOMBRE")//Relaciona el atributo con la columna de la tabla EMPLEADOS_BD
		private Integer id;
		@Column(name = "NOMBRE")
		private String nombre;
		@Column(name = "GENERO")
		private String genero;
		@Column(name = "EDAD")
		private int edad;
		@Column(name="AREA")
		private String area;
		
		
		public Empleados(Integer id, String nombre, String genero, int edad, String area) {
			this.id = id;
			this.nombre = nombre;
			this.genero = genero;
			this.edad = edad;
			this.area = area;
		}


		public Empleados() {
		}


		@Override
		public String toString() {
			return "Empleados [id=" + id + ", nombre=" + nombre + ", genero=" + genero + ", edad=" + edad + ", area="
					+ area + "]";
		}


		public Integer getId() {
			return id;
		}


		public void setId(Integer id) {
			this.id = id;
		}


		public String getNombre() {
			return nombre;
		}


		public void setNombre(String nombre) {
			this.nombre = nombre;
		}


		public String getGenero() {
			return genero;
		}


		public void setGenero(String genero) {
			this.genero = genero;
		}


		public int getEdad() {
			return edad;
		}


		public void setEdad(int edad) {
			this.edad = edad;
		}


		public String getArea() {
			return area;
		}


		public void setArea(String area) {
			this.area = area;
		}
		
		
		
		
}
