package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class CrearPersona
 */
@WebServlet("/CrearPersona")
public class CrearPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public CrearPersona() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1.- Obtengo parametros (si me los envían)
		
		// 2.- Hablo con el modelo para obtener datos (si los necesito)
		
		// 3.- Envío los datos a la vista
		request.getRequestDispatcher("crear.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// 1.- Obtengo parametros (si me los envían)
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");
		String cedula = request.getParameter("cedula");
		
		// 2.- Hablo con el modelo para obtener datos (si los necesito)
		Persona persona = new Persona(null, cedula, nombre, apellido);
		Persona.crear(persona);
		
		// 3.- Envío los datos a la vista
		response.sendRedirect("listar");
	}

}
