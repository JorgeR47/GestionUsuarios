package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/CrearPersona")
public class CrearPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public CrearPersona() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8"); // para uso de tildes, ñ
		// 1.- Obtengo parametros (si me los envia)
		String cedula = request.getParameter("cedula");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");

		// Formo a la persona
		Persona personaNueva = new Persona(null, cedula, nombre, apellido);

		// 2.- Hablo con el modelo para obtener datos (si los necesito)
		PersonaDAO dao = new PersonaDAO();

		try {

			if (dao.existeCedula(cedula, null)) {
				request.setAttribute("error", "La cédula ya está registrada. Corríjala.");
				request.setAttribute("persona", personaNueva);
				request.getRequestDispatcher("crear.jsp").forward(request, response);
				return;
			}

			boolean creado = dao.crear(personaNueva);

			if (creado) {
				// 3.- Envio los datos a la vista
				response.sendRedirect(request.getContextPath() + "/listar");
			} else {
				response.sendError(500, "No se pudo crear el usuario");
			}

		} catch (SQLException e) {
			throw new ServletException("Error al crear el usuario", e);
		}
	}

}
