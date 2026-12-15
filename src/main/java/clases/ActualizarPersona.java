package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.eclipse.tags.shaded.org.apache.regexp.RE;

/**
 * Servlet implementation class ActualizarPersona
 */
@WebServlet("/ActualizarPersona")
public class ActualizarPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ActualizarPersona() {
		super();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1 - obtengo parametros, si me los envian
		Integer id = Integer.parseInt(request.getParameter("id")); //viene en cadena de texto, lo quiero como entero 
		
		
				// 2 - hablo con el modelo para obtener datos, si los necesito 
		Persona enviada = Persona.getById(id);
		
				
				// 3 - envio datros a la vista
		// no sirve Persona.listar();
		// no sirve  request.getRequestDispatcher("listar.jsp").forward(request, response); //solo envio request, responso. aun no la lista de usarios
		
		request.setAttribute("persona", enviada);
		request.getRequestDispatcher("Actualizar.jsp").forward(request, response); // CAMBIO: reenvia al formulario

				// 4 - envio datros a la vista
				
				//http://localhost:8080/GestionUsuarios/listar
	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		
		// 1 - obtengo parametros, si me los envian
				String id=request.getParameter("id");
				String nombre=request.getParameter("nombre");
				String apellido=request.getParameter("apellido");
				String cedula=request.getParameter("cedula");
				
				Persona personaPorActualizar = new Persona(Integer.parseInt(id), cedula, nombre, apellido);

				
						// 2 - hablo con el modelo para obtener datos, si los necesito 
				Persona.update(personaPorActualizar);
						
						// 3 - envio datros a la vista
				response.sendRedirect("listar");
				
	}

}
