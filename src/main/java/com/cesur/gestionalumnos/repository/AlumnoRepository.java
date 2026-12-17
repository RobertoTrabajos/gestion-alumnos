package com.cesur.gestionalumnos.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.nio.file.Files;
import com.cesur.gestionalumnos.model.Alumno;

public class AlumnoRepository {
	private Path ruta;

    public AlumnoRepository(Path ruta) {
        this.ruta = ruta;
    }

    public void guardar(Alumno alumno) throws IOException {
    	String registro = alumno.getNombre() + ";" + alumno.getEdad() + ";" + alumno.getCiclo();
    	Files.createDirectories(ruta.getParent());
    	
    	try (BufferedWriter bw = Files.newBufferedWriter(ruta, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
    		bw.write(registro);
    		bw.newLine();
    	}
    }

    public ArrayList<Alumno> obtenerTodos() throws IOException {
    	ArrayList<Alumno> lista = new ArrayList<>();
    	
        if (!Files.exists(ruta)) {
        	return lista;
        }
        
    	try (BufferedReader br = Files.newBufferedReader(ruta)) {
    		String linea;
    		while ((linea = br.readLine()) != null) {
    			String[] campos = linea.split(";");

    			String nombre = campos[0];
    			int edad = Integer.parseInt(campos[1]);
    			String ciclo = campos[2];

        		Alumno alumno = new Alumno(nombre, edad, ciclo);
        		lista.add(alumno);
        	}
        	
        	return lista;
        }
    }
    
    public ArrayList<Alumno> buscarPorNombre(String nombre) throws IOException {
    	ArrayList<Alumno> resultado = new ArrayList<>();
    	ArrayList<Alumno> lista = obtenerTodos();
    	
    	for (Alumno alumno : lista) {
    		if (alumno.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
    			resultado.add(alumno);
    		}
    	}
    	
    	return resultado;
    }
    
    public boolean eliminarPorNombre(String nombre) throws IOException {
    	ArrayList<Alumno> alumnos = obtenerTodos();
    	boolean alumnoEncontrado = false;
    	
    	for (int i = 0; i < alumnos.size(); i++) {
			if (alumnos.get(i).getNombre().equalsIgnoreCase(nombre)) {
				alumnos.remove(i);
				alumnoEncontrado = true;
				break;
			}
		}
    	
    	if (!alumnoEncontrado) {
    		return false;
    	}
    	
    	sobrescribirTodos(alumnos);
    	return alumnoEncontrado;
    }
    
	public void guardarTodos(ArrayList<Alumno> alumnos) throws IOException {
		for (Alumno alumno : alumnos) {
			guardar(alumno);
		}
	}
	
	public void sobrescribirTodos(ArrayList<Alumno> alumnos) throws IOException {
		try (BufferedWriter bw = Files.newBufferedWriter(ruta, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
			for (Alumno alumno : alumnos) {
				bw.write(alumno.getNombre() + ";" + alumno.getEdad() + ";" + alumno.getCiclo());
				bw.newLine();
			}
		}
	}
}
