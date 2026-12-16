package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/ActualizarPersona")
public class ActualizarPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ActualizarPersona() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// primer paso obtener parametros si son enviados

		Integer id = Integer.parseInt(request.getParameter("id"));

		// segundo, hablo coiin el modelo para obtener datos, si los necesito

		Persona enviada = Persona.getById(id);

		Persona.update(enviada);

		// tercero, envio los datos a la vista
		request.setAttribute("persona", enviada);
		request.getRequestDispatcher("actualizar.jsp").forward(request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// primer paso obtener parametros si son enviados

		Integer id = Integer.parseInt(request.getParameter("id"));
		String cedula = request.getParameter("cedula");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");

		// segundo, hablo coiin el modelo para obtener datos, si los necesito

		Persona actualizar = new Persona(id, cedula, nombre, apellido);
		Persona.update(actualizar);

		// tercero, envio los datos a la vista
		response.sendRedirect("listar");

	}

}
