package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Entity: clase de datos (JavaBean) de una persona del sistema.
 * <p>
 * Además de los atributos pedidos (id, cedula, nombre, apellido, contrasena)
 * incluye {@code correo} y {@code rol}, que el CU01 necesita para autenticar y
 * para abrir el panel correcto (supuesto 5 del DSD).
 */
public class Persona implements Serializable {

	private static final long serialVersionUID = 1L;

	private int id;
	private String cedula;
	private String nombre;
	private String apellido;
	private String correo;
	private String contrasena;
	private Rol rol;

	private static List<Persona> PERSONAS = null;

	public Persona() {
	}

	public Persona(int id, String cedula, String nombre, String apellido, String correo, String contrasena, Rol rol) {
		this.id = id;
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
		this.correo = correo;
		this.contrasena = contrasena;
		this.rol = rol;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public Rol getRol() {
		return rol;
	}

	public void setRol(Rol rol) {
		this.rol = rol;
	}

	/** Dos personas son iguales si tienen el mismo id. */
	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Persona otra = (Persona) o;
		return id == otra.id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	/** No incluye la contraseña para que no aparezca en logs. */
	@Override
	public String toString() {
		return "Persona{id=" + id + ", cedula='" + cedula + '\'' + ", nombre='" + nombre + '\'' + ", apellido='"
				+ apellido + '\'' + ", correo='" + correo + '\'' + ", rol=" + rol + '}';
	}

	// ******************** Métodos de acceso a datos ****************

	/** Retorna una copia de la lista de personas. */
	public static List<Persona> obtenerTodos() {
		if (PERSONAS == null) {
			PERSONAS = new ArrayList<Persona>();
			PERSONAS.add(new Persona(1, "1712345678", "Ana", "Torres", "ana@biblioweb.ec", "ana123", Rol.USUARIO));
			PERSONAS.add(new Persona(2, "1723456789", "Luis", "Mena", "luis@biblioweb.ec", "luis123", Rol.USUARIO));
			PERSONAS.add(
					new Persona(3, "1734567890", "Marta", "Vega", "marta@biblioweb.ec", "marta123", Rol.BIBLIOTECARIO));

			return new ArrayList<>(PERSONAS);
		}

		return PERSONAS;
	}

	/** Retorna la persona con ese id, o null si no existe. */
	public static Persona obtenerPorId(int id) {
		for (Persona persona : PERSONAS) {
			if (persona.getId() == id) {
				return persona;
			}
		}
		return null;
	}

	/** Retorna la primera persona con ese correo, o null si no existe. */
	public static Persona getByCorreo(String correo) {
		for (Persona persona : PERSONAS) {
			if (mismoCorreo(persona.getCorreo(), correo)) {
				return persona;
			}
		}
		return null;
	}

	/** Cuenta cuántas personas tienen ese correo. */
	private static int contarPersonasPorCorreo(String correo) {
		int total = 0;
		for (Persona persona : obtenerTodos()) {
			if (mismoCorreo(persona.getCorreo(), correo)) {
				total++;
			}
		}
		return total;
	}



	/** Reemplaza la persona que tiene el mismo id. Retorna false si no existe. */
	public static boolean actualizar(Persona persona) {
		for (int i = 0; i < obtenerTodos().size(); i++) {
			if (PERSONAS.get(i).getId() == persona.getId()) {
				PERSONAS.set(i, persona);
				return true;
			}
		}
		return false;
	}

	/** Elimina la persona con ese id. Retorna false si no existe. */
	public static boolean delete(int id) {
		return PERSONAS.removeIf(persona -> persona.getId() == id);
	}

	/** Compara dos correos sin distinguir mayúsculas y aceptando null. */
	private static boolean mismoCorreo(String a, String b) {
		return a != null && a.equalsIgnoreCase(b);
	}
	
	 /**
     * Valida que exista una persona con ese correo y que no esté duplicado.
     *
     * @return true si el correo pertenece a exactamente una persona
     */
    public static boolean validarCorreo(String correo) {
        if (correo == null || correo.isBlank()) {
            return false;
        }
        int total = contarPersonasPorCorreo(correo.trim());
        return total == 1;
    }
    /**
     * Busca una persona con ese correo y esa contraseña.
     *
     * @return la persona autenticada, o null si las credenciales no coinciden
     */
    public static Persona validar(String correo, String contrasena) {
        if (correo == null || contrasena == null) {
            return null;
        }
        Persona persona = getByCorreo(correo.trim());
        if (persona != null && contrasena.equals(persona.getContrasena())) {
            return persona;
        }
        return null;
    }
	/**
	 * Agrega una persona nueva a la lista, asignándole el siguiente id.
	 *
	 * @return la persona creada, con su id
	 */

    public static boolean registrarPersona(Persona persona) {
        String correo = persona.getCorreo();
        int total = contarPersonasPorCorreo(correo);
        if (total == 0) {
            persona.setRol(Rol.USUARIO);
            
            int siguienteId = 1;
    		for (Persona existente : obtenerTodos()) {
    			siguienteId = Math.max(siguienteId, existente.getId() + 1);
    		}
    		persona.setId(siguienteId);
    		PERSONAS.add(persona);            
            return true;
        }
        return false;
    }
    /**
     * CU14: indica si el solicitante puede eliminar la persona con ese id.
     * Nadie puede eliminar su propia cuenta.
     */
    public static boolean puedeEliminar(int id, Persona solicitante) {
        return solicitante != null && solicitante.getId() != id;
    }

    /**
     * CU14: elimina la persona con ese id, salvo que sea la cuenta del
     * propio solicitante.
     *
     * @return true si se eliminó, false si es la cuenta propia o no existía
     */
    public static boolean eliminar(int id, Persona solicitante) {
        if (!puedeEliminar(id, solicitante)) {
            return false;
        }
        return delete(id);
    }
}
