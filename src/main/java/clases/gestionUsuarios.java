package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List; 
/**
 * Servlet implementation class gestionUsuariosç
 * esta es la notación: @WebServlet("/gestionUsuarios")
 */
@WebServlet("/gestionUsuarios")
public class gestionUsuarios extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public gestionUsuarios() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1 - obtengo parametros, si me los envian
		
		// 2 - hablo con el modelo para obtener datos, si los necesito 
		List <Persona> personas=Persona.listar(); // me entrega una lista de personas
		
		// 3 - envio datros a la vista
		request.setAttribute("personas", personas);
		request.getRequestDispatcher("listar.jsp").forward(request, response);
		// 4 - envio datros a la vista
		
		// http://localhost:8080/GestionUsuarios/listar
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

}
