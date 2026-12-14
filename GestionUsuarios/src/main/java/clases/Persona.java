package clases;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Persona implements Serializable{
	private static final long serialVersionUID = 1L;
	private Integer id;
	private String cedula;
	private String nombre;
	private String apellido;

	private static List<Persona> personas = null;
	
	
	public Persona() {
		
	}
	
	

	public Persona(Integer id, String cedula, String nombre, String apellido) {
		super();
		this.id = id;
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
	}



	public String getCedula() {
		return cedula;
	}

	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	@Override
	public String toString() {
		return "Persona [id=" + id + ", cedula=" + cedula + ", nombre=" + nombre + ", apellido=" + apellido + "]";
	}
	
	
	// Operaciones CRUD sobre Persona
	
	public static List<Persona> listar(){
		if(personas == null) {
			personas = new ArrayList<Persona>();
			personas.add(new Persona(1, "1716151423","Juan", "Alcazar"));
			personas.add(new Persona(2, "1715151423","Pedro", "Cervantes"));
			personas.add(new Persona(3, "1718151423","Maria", "Aulestia"));
		}
		return personas;
	}
	public static Persona getById(Integer id) {
		for (Persona persona : listar()) {
			if(persona.getId()== id) {
				return persona;
			}
		}
		return null;
	}
	public static void update(Persona p) {
		for(int i=0; i< listar().size(); i++) {
			Persona actual = listar().get(i);
			if(actual.getId()== p.getId()) {
				listar().set(i,p);
			}
		}
	}
	public static void crear(Persona p) {

		int contador = 0;
		for(Persona actual : listar()) {
			
			if(actual.getId() > contador) {
				contador = actual.getId();
			}
		}	
		p.setId(contador+1);
		listar().add(p);
	}
	public static void eliminar(Integer id) {
		
	}
	
}
