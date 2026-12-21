package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.sql.SQLException;

@WebServlet("/ActualizarPersona")
public class ActualizarPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ActualizarPersona() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// 1. Obtengo el parámetro
		Integer id = Integer.parseInt(request.getParameter("id"));

		try {
			// 2. Hablo con el DAO para traer la persona desde MySQL
			PersonaDAO personaDAO = new PersonaDAO();
			Persona persona = personaDAO.buscarPorId(id);

			// Si nadie tiene ese id, regreso a la lista
			if (persona == null) {
				response.sendRedirect("listar");
				return;
			}

			// 3. Envío los datos a la vista
			request.setAttribute("persona", persona);
			request.getRequestDispatcher("actualizar.jsp").forward(request, response);

		} catch (SQLException e) {
			throw new ServletException("Error al buscar el usuario en MySQL", e);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8"); // para uso de tildes, ñ
		// 1. Obtengo los parámetros del formulario
		Integer id = Integer.parseInt(request.getParameter("id"));
		String cedula = request.getParameter("cedula");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");

		Persona persona = new Persona(id, cedula, nombre, apellido);

		try {

			// 2. Hablo con el DAO para guardar en MySQL
			PersonaDAO personaDAO = new PersonaDAO();

			if (personaDAO.existeCedula(cedula, id)) {
				request.setAttribute("error", "La cédula ya está registrada. Corríjala.");
				request.setAttribute("persona", persona);
				request.getRequestDispatcher("actualizar.jsp").forward(request, response);
				return;
			}

			personaDAO.actualizar(persona);

			// 3. Regreso a la lista
			response.sendRedirect("listar");

		} catch (SQLException e) {
			throw new ServletException("Error al actualizar el usuario en MySQL", e);
		}
	}

}
