package com.cesur.gestionalumnos.service;

import java.io.IOException;
import java.util.ArrayList;
import java.nio.file.Path;
import com.cesur.gestionalumnos.repository.AlumnoRepository;
import com.cesur.gestionalumnos.repository.AlumnoJsonRepository;
import com.cesur.gestionalumnos.model.Alumno;

public class AlumnoService {

    private AlumnoRepository repository;
    private AlumnoJsonRepository jsonRepository;

    public AlumnoService(AlumnoRepository repository, AlumnoJsonRepository jsonRepository) {
        this.repository = repository;
        this.jsonRepository = jsonRepository;
    }

    public void registrarAlumno(String nombre, int edad, String ciclo) throws IOException {
    	Alumno alumno = new Alumno(nombre, edad, ciclo);
    	repository.guardar(alumno);
    }

    public ArrayList<Alumno> listarAlumnos() throws IOException {
    	return repository.obtenerTodos();
    }
    
    public ArrayList<Alumno> buscarPorNombre(String nombre) throws IOException {
    	return repository.buscarPorNombre(nombre);
    }
    
    public boolean eliminarAlumno(String nombre) throws IOException {
    	return repository.eliminarPorNombre(nombre);
    }
    
    public void exportarAlumnos(Path ruta) throws IOException {
    	ArrayList<Alumno> alumnos = repository.obtenerTodos();
    	jsonRepository.escribir(ruta, alumnos);
    }
    
    public void importarAlumnos(Path ruta) throws IOException {
    	ArrayList<Alumno> alumnos = jsonRepository.leer(ruta);
    	repository.guardarTodos(alumnos);
    }
    
    public void importarYReemplazarAlumnos(Path ruta) throws IOException {
    	ArrayList<Alumno> alumnos = jsonRepository.leer(ruta);
    	repository.sobrescribirTodos(alumnos);
    }
    
    public ArrayList<Alumno> buscarAlumnosPorCiclo(String ciclo) throws IOException {
    	ArrayList<Alumno> alumnos = repository.obtenerTodos();
    	ArrayList<Alumno> encontrados = new ArrayList<>();
    	
    	for (Alumno alumno : alumnos) {
    		if (alumno.getCiclo().equalsIgnoreCase(ciclo)) {
    			encontrados.add(alumno);
    		}
    	}
    	
    	return encontrados;
    }
    
    public boolean modificarAlumnoPorNombre(String nombreActual, String nombreNuevo, int edad, String ciclo) throws IOException {
    	ArrayList<Alumno> alumnos = repository.obtenerTodos();
    	
    	for (Alumno alumno : alumnos) {
    		if (alumno.getNombre().equalsIgnoreCase(nombreActual)) {
    			alumno.setNombre(nombreNuevo);
    			alumno.setEdad(edad);
    			alumno.setCiclo(ciclo);
    			
    			repository.sobrescribirTodos(alumnos);
    			
    			return true;
    		}
    	}
    	
    	return false;
    }
    
    public boolean exportarAlumnosPorCicloAJson(Path rutaJson, String ciclo) throws IOException {
    	ArrayList<Alumno> alumnos = buscarAlumnosPorCiclo(ciclo);
    	
    	if (alumnos.isEmpty()) {
    		return false;
    	}
    	
    	jsonRepository.escribir(rutaJson, alumnos);
    	return true;
    }
    
    public double edadMediaDeAlumnos(ArrayList<Alumno> alumnos) {
    	int sumaEdades = 0;
    	
    	for (Alumno alumno : alumnos) {
    		sumaEdades += alumno.getEdad();
    	}
    	
    	return (double) sumaEdades / alumnos.size();
    }
    
    public Alumno alumnoDeMayorEdad(ArrayList<Alumno> alumnos) {
    	Alumno mayor = alumnos.get(0);
    	
    	
    	for (Alumno alumno : alumnos) {
    		if (mayor.getEdad() < alumno.getEdad()) {
    			mayor = alumno;
    		}
    	}
    	
    	return mayor;
    }
    
    public Alumno alumnoDeMenorEdad(ArrayList<Alumno> alumnos) {
    	Alumno menor = alumnos.get(0);
    	
    	
    	for (Alumno alumno : alumnos) {
    		if (menor.getEdad() > alumno.getEdad()) {
    			menor = alumno;
    		}
    	}
    	
    	return menor;
    }
}