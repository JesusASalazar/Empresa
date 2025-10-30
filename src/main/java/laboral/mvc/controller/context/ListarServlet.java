package laboral.mvc.controller.context;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;
import laboral.mvc.model.service.EmpleadoService;
import laboral.mvc.view.dto.EmpleadoDTO;
import java.io.IOException;
import java.util.List;


/**
 * Servlet encargado de cargar a <code>listar.jsp</code> con los datos
 * necesarios para la tabla de clientes.
 *
 * <p>
 * Este Servlet llama a {@link EmpleadoService#getAll()} y lo envia
 * a <code>listar.jsp</code>.
 * </p>
 *
 * <p><strong>Mapeo:</strong></p>
 * <ul>
 *   <li><code>/listar</code></li>
 * </ul>
 */
@WebServlet(urlPatterns = {"/listar"}, loadOnStartup = 1)
public class ListarServlet extends SpringServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        EmpleadoService service = getService(EmpleadoService.class);
        try {
            List<EmpleadoDTO> lista = service.getAll();
            request.setAttribute("lista", lista);

            RequestDispatcher dispatcher = request.getRequestDispatcher("/views/listar.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
    }
}