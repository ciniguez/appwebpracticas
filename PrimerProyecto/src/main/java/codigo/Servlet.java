package codigo;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Servlet")
public class Servlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Auto chevrolet = new Auto(1, "Chevrolet", 2022, false);
		System.out.println(chevrolet);
		
		List<Auto> autos = new ArrayList<Auto>();
		autos.add(new Auto(1, "Chevrolet", 2022, false));
		autos.add(new Auto(2, "Toyota", 2021, false));
		autos.add(new Auto(3, "Tesla", 2023, true));
		
		req.setAttribute("wachiturro", autos);
		req.setAttribute("auto", chevrolet);
		req.getRequestDispatcher("vista.jsp").forward(req, resp);
		
		
		/*
		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Servlet</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h1>Servlet</h1>");
		out.println("<p>Auto: " + chevrolet + "</p>");
		out.println("</body>");
		out.println("</html>");
		*/
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	}
	
	

}
