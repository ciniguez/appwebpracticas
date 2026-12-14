package clases;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/listar")
public class GestionUsuarios extends HttpServlet{

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1.- Obtengo parametros (si me los envían)
		
		// 2.- Hablo con el modelo para obtener datos (si los necesito)
		
		List<Persona> personas = Persona.listar();
		
		// 3.- Envío los datos a la vista
		request.setAttribute("personas", personas);
		request.getRequestDispatcher("listar.jsp").forward(request, response);
		
		
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}
	
	
	

}
