package com.cesur.gestionalumnos.model;

public class Alumno {
	private String nombre;
	private int edad;
	private String ciclo;
	
	public Alumno() {
	}
	
	public Alumno(String nombre, int edad, String ciclo) {
		this.nombre = nombre;
		this.edad = edad;
		this.ciclo = ciclo;
	}
	
	@Override
	public String toString() {
		return nombre + " - " + edad + " años - " + ciclo;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public int getEdad() {
		return edad;
	}
	
	public String getCiclo() {
		return ciclo;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	public void setCiclo(String ciclo) {
		this.ciclo = ciclo;
	}
}
