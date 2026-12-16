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
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    try {
	        PersonaDAO personaDAO = new PersonaDAO();
	        List<Persona> personas = personaDAO.listar();

	        request.setAttribute("prueba", personas);
	        request.getRequestDispatcher("listar.jsp").forward(request, response);

	    } catch (java.sql.SQLException e) {
	        throw new ServletException("Error al consultar las personas en MySQL", e);
	    }
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	}
	
	

}
