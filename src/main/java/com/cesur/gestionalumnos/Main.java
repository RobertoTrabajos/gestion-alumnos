package com.cesur.gestionalumnos;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.ArrayList;
import com.cesur.gestionalumnos.model.Alumno;
import com.cesur.gestionalumnos.service.AlumnoService;
import com.cesur.gestionalumnos.repository.AlumnoRepository;
import com.cesur.gestionalumnos.repository.AlumnoJsonRepository;

public class Main {
	public static void registrarAlumno(Scanner sc, AlumnoService service) {
		System.out.print("Nombre: ");
		String nombre = sc.nextLine();
		
		System.out.print("Edad: ");
		int edad;
		try {
			edad = Integer.parseInt(sc.nextLine());
		} catch (NumberFormatException e) {
			System.out.println("Edad no válida. Operación cancelada");
			return;
		}
		
		System.out.print("Ciclo: ");
		String ciclo = sc.nextLine();
		
		try {
			service.registrarAlumno(nombre, edad, ciclo);
			System.out.println("");
			System.out.println("Alumno registrado correctamente.");
		} catch (IOException e) {
			System.out.println("No se pudo registrar el alumno.");
		}
	}
	
	public static void mostrarAlumnos(Scanner sc, AlumnoService service) {
		try {
			ArrayList<Alumno> lista = service.listarAlumnos();
			
			if (lista.isEmpty()) {
				System.out.println("Está vacío");
				return;
			}
			
			System.out.println("===== ALUMNOS REGISTRADOS =====");
			System.out.println("");
			for (Alumno alumno : lista) {
				System.out.println(alumno.toString());
			}
		} catch(IOException e) {
			System.out.println("No se pudieron leer los alumnos.");
		}
	}
	
	public static void buscarAlumno(Scanner sc, AlumnoService service) {
		System.out.print("Introduce el nombre que deseas buscar: ");
		String nombre = sc.nextLine();
		
		try {
			ArrayList<Alumno> lista = service.buscarPorNombre(nombre);
			
			if (lista.isEmpty()) {
				System.out.println("No se encontraron alumnos con ese nombre.");
			} else {
				System.out.println("===== RESULTADOS =====");
				System.out.println("");
				
				for (Alumno alumno : lista) {
					System.out.println(alumno.toString());
				}
			}
		} catch (IOException e) {
			System.out.println("No se pudieron leer los alumnos.");
		}
	}
	
	public static void eliminarAlumno(Scanner sc, AlumnoService service) {
		System.out.print("Introduce el nombre del alumno: ");
		String nombre = sc.nextLine();
		
		try {
			boolean alumnoEliminado = service.eliminarAlumno(nombre);
			
			if (alumnoEliminado) {
				System.out.println("Alumno eliminado correctamente.");
			} else {
				System.out.println("No se encontró ningún alumno con ese nombre.");
			}
		} catch (IOException e) {
			System.out.println("No se pudo eliminar el alumno.");
		}
		
	}
	
	public static void exportarAJson(Scanner sc, AlumnoService service) {
		System.out.println("Introduce la ruta del archivo JSON:");
		String nombreArchivo = sc.nextLine();
		Path rutaJson = Path.of(nombreArchivo);
		
		try {
			service.exportarAlumnos(rutaJson);
			System.out.println("Alumnos exportados correctamente.");
		} catch (IOException e) {
			System.out.println("No se pudo exportar el archivo. Comprueba la ruta.");
		}
		
	}
	
	public static void importarDesdeJson(Scanner sc, AlumnoService service) {
		System.out.println("===== IMPORTAR ALUMNOS =====");
		System.out.println("");
		System.out.println("1. Añadir alumnos a los existentes");
		System.out.println("2. Reemplazar todos los alumnos");
		System.out.println("3. Cancelar");
		System.out.println("");
		System.out.print("Selecciona una opción: ");
		
		String entradaSubmenu = sc.nextLine();
		
		int opcion;
		
		try {
			opcion = Integer.parseInt(entradaSubmenu);
		} catch (NumberFormatException e) {
			System.out.println("Opción no válida. Volviendo al menú principal.");
			return;
		}
		
		Path rutaJson;
		
		switch (opcion) {
		case 1:
			System.out.println("Introduce la ruta del archivo JSON");
			rutaJson = Path.of(sc.nextLine());
			
			try {
				service.importarAlumnos(rutaJson);
				System.out.println("Alumnos importados correctamente");
			} catch (IOException e) {
				System.out.println("No se pudo importar el archivo. Comprueba la ruta y el contenido.");
			}
			
			break;
		case 2:
			System.out.println("Introduce la ruta del archivo JSON");
			rutaJson = Path.of(sc.nextLine());
			
			System.out.println("ATENCION: se reemplazarán todos los alumnos existentes.");
			System.out.print("¿Deseas continuar? (S/N): ");
			String confirmacion = sc.nextLine();
			
			if (confirmacion.equalsIgnoreCase("S")) {
				try {
					service.importarYReemplazarAlumnos(rutaJson);
					System.out.println("Alumnos importados correctamente.");
				} catch (IOException e) {
					System.out.println("No se pudo importar el archivo. Comprueba la ruta y el contenido.");
				}
			} else {
				System.out.println("Operación cancelada");
			}
			
			break;
		case 3:
			System.out.println("Operación cancelada");
			break;
		default:
			System.out.println("Opción no válida. Volviendo al menú principal.");
		}
	}
	
	public static void buscarAlumnosPorCiclo(Scanner sc, AlumnoService service) {
		System.out.print("Introduce el ciclo formativo: ");
		String ciclo = sc.nextLine();
		
		try {
			ArrayList<Alumno> encontrados = service.buscarAlumnosPorCiclo(ciclo);
			
			if (encontrados.isEmpty()) {
				System.out.println("No se encontraron alumnos matriculados en ese ciclo");
			} else {
				System.out.println("");
				System.out.println("Alumnos encontrados:");
				System.out.println("");
				
				for (Alumno alumno : encontrados) {
					System.out.println(alumno.toString());
				}
			}
		} catch (IOException e) {
			System.out.println("No se pudieron leer los alumnos.");
		}
	}
	
	public static void modificarAlumnoPorNombre(Scanner sc, AlumnoService service) {
		System.out.print("Introduce el nombre del alumno que se desea modificar: ");
		String nombreActual = sc.nextLine();
		
		System.out.println("");
		
		System.out.print("Introduce el nuevo nombre: ");
		String nombreNuevo = sc.nextLine();
		
		System.out.print("Introduce la nueva edad: ");
		int edad;
		try {
			edad = Integer.parseInt(sc.nextLine());
		} catch (NumberFormatException e) {
			System.out.println("Edad no válida. Operación cancelada");
			return;
		}
		
		System.out.print("Introduce el nuevo ciclo: ");
		String ciclo = sc.nextLine();
		
		System.out.println("");
		
		try {
			boolean alumnoModificado = service.modificarAlumnoPorNombre(nombreActual, nombreNuevo, edad, ciclo);
			
			if (alumnoModificado) {
				System.out.println("Alumno modificado correctamente");
			} else {
				System.out.println("No se encontró ningún alumno con ese nombre");
			}
		} catch (IOException e) {
			System.out.println("No se pudo modificar el alumno.");
		}
	}
	
	public static void exportarAlumnosPorCicloAJson(Scanner sc, AlumnoService service) {
		System.out.print("Introduce el ciclo formativo: ");
		String ciclo = sc.nextLine();
		
		System.out.println("Introduce la ruta del archivo JSON: ");
		String rutaTexto = sc.nextLine();
		Path rutaJson = Path.of(rutaTexto);
		
		try {
			boolean exportado = service.exportarAlumnosPorCicloAJson(rutaJson, ciclo);
			
			if (exportado) {
				System.out.println("Alumnos exportados correctamente.");
			} else {
				System.out.println("No hay alumnos matriculados en este ciclo. No se ha guardado el archivo");
			}
		} catch (IOException e) {
			System.out.println("No se pudo exportar el archivo. Comprueba la ruta.");
		}
	}
	
	public static void mostrarEstadisticas(Scanner sc, AlumnoService service) {
		try {
			ArrayList<Alumno> alumnos = service.listarAlumnos();
			
			if (alumnos.isEmpty()) {
				System.out.println("No hay alumnos registrados");
				return;
			}
			System.out.println("==== ESTADISTICAS =====");
			System.out.println("Total de alumnos: " + alumnos.size());
			System.out.println("Edad media: " + String.format("%.1f", service.edadMediaDeAlumnos(alumnos)) + " años");
			System.out.println("");
			System.out.println("Alumno de mayor edad:");
			System.out.println(service.alumnoDeMayorEdad(alumnos));
			System.out.println("");
			System.out.println("Alumno de menor edad:");
			System.out.println(service.alumnoDeMenorEdad(alumnos));
		} catch (IOException e) {
			System.out.println("No se pudieron calcular las estadísticas");
		}
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Path ruta = Path.of("datos", "alumnos.txt");

		AlumnoRepository repository = new AlumnoRepository(ruta);
		AlumnoJsonRepository jsonRepository = new AlumnoJsonRepository();
		AlumnoService service = new AlumnoService(repository, jsonRepository);
		
		int opcion = 0;
		
		do {
			System.out.println("===== GESTION DE ALUMNOS =====");
			System.out.println("");
			System.out.println("1. Registrar alumno");
			System.out.println("2. Mostrar alumnos");
			System.out.println("3. Buscar alumno");
			System.out.println("4. Eliminar alumno por nombre");
			System.out.println("5. Exportar alumnos a JSON");
			System.out.println("6. Importar alumnos desde JSON");
			System.out.println("7. Buscar alumnos por ciclo");
			System.out.println("8. Modificar alumno por nombre");
			System.out.println("9. Exportar alumnos por ciclo a JSON");
			System.out.println("10. Mostrar estadisticas");
			System.out.println("0. Salir");
			System.out.println("");
			System.out.print("Selecciona una opcion: ");
			String entrada = sc.nextLine();
			
			try {
				opcion = Integer.parseInt(entrada.trim());
			} catch (NumberFormatException e) {
				System.out.println("Introduce un número válido");
				continue;
			}
			
			System.out.println("");
			
			switch (opcion) {
			case 1:
				registrarAlumno(sc, service);
				break;
			case 2:
				mostrarAlumnos(sc, service);
				break;
			case 3:
				buscarAlumno(sc, service);
				break;
			case 4:
				eliminarAlumno(sc, service);
				break;
			case 5:
				exportarAJson(sc, service);
				break;
			case 6:
				importarDesdeJson(sc, service);
				break;
			case 7:
				buscarAlumnosPorCiclo(sc, service);
				break;
			case 8:
				modificarAlumnoPorNombre(sc, service);
				break;
			case 9:
				exportarAlumnosPorCicloAJson(sc, service);
				break;
			case 10:
				mostrarEstadisticas(sc, service);
				break;
			case 0:
				System.out.println("Saliendo");
				break;
			default:
				System.out.println("Opción no válida");
			}
			
			System.out.println("");
		} while (opcion != 0);
		
		sc.close();
	}
}
