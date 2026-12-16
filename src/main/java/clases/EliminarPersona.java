package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/EliminarPersona")
public class EliminarPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public EliminarPersona() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());

		// primer paso obtener parametros si son enviados

		Integer id = Integer.parseInt(request.getParameter("id"));

		try {
			// 2. Hablo con el DAO para eliminar en MySQL
			PersonaDAO personaDAO = new PersonaDAO();
			personaDAO.eliminar(id);

			// 3. Regreso al listado
			response.sendRedirect("listar");

		} catch (SQLException e) {
			throw new ServletException("Error al eliminar la persona en MySQL", e);
		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
