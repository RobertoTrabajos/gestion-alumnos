package com.cesur.gestionalumnos.repository;

import com.cesur.gestionalumnos.model.Alumno;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class AlumnoJsonRepository {
	
	private ObjectMapper mapper;
	
	public AlumnoJsonRepository() {
		this.mapper = new ObjectMapper();
	}
	
	public ArrayList<Alumno> leer(Path ruta) throws IOException {
		return mapper.readValue(ruta.toFile(), new TypeReference<ArrayList<Alumno>>() {} );
	}
	
	public void escribir(Path ruta, ArrayList<Alumno> alumnos) throws IOException {
		if (ruta.getParent() != null) {
			Files.createDirectories(ruta.getParent());
		}
		
		mapper.writerWithDefaultPrettyPrinter().writeValue(ruta.toFile(), alumnos);
	}
}
