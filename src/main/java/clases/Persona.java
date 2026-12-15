package clases;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Persona extends Serializable {

	private String cedula;
	private String nombre;
	private String apellido;
	private static List<Persona> personas;

	public Persona(String cedula, String nombre, String apellido) {
		super();
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
	}

	public Persona() {
	}

	@Override
	public String toString() {
		return "Persona [cedula=" + cedula + ", nombre=" + nombre + ", apellido=" + apellido + "]";
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	// CRUD PARA PERSONA
	private static List<Persona> listar() {
		if (personas == null) {
			personas = new ArrayList<Persona>();
			personas.add(new Persona(1, "12312313", "juAN", "PEREZ"));
			personas.add(new Persona(3, "12312313", "Pedro", "PEREZ"));
			personas.add(new Persona(2, "12312313", "maria", "PEREZ"));
			personas.add(new Persona(4, "12312313", "marta", "PEREZ"));

		}
		return null;
	}

	private static Persona getById(Integer id) {
		for (Persona persona : listar()) {
			if (persona.getId() == id) {
				return persona;
			}
		}
		return null;
	}

	private static void update(Persona p) {
		for (int i=0; i<listar().size();i++) {
			Persona actual = listar().get(i);
		
			if (actual.getId() == p.getId()) {
				listar.set();
			}
		}
		return null;

	}

	private static void crear(Persona p) {

	}

	private static void eliminar(Persona p) {

	}

}
