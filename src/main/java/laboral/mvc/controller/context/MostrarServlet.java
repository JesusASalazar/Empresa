package laboral.mvc.controller.context;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import laboral.mvc.model.service.EmpleadoService;
import laboral.mvc.view.dto.EmpleadoDTO;
import laboral.rules.exceptions.EntityNotFoundException;
import java.io.IOException;

/**
 * Servlet encargado de mostrar los datos de un empleado
 * seleccionado por el usuario por su dni en la pagina
 * <code>mostrar.jsp</code>.
 *
 * <p>
 * Este Servlet llama a {@link EmpleadoService#findById(dni)} y lo envia
 * a <code>mostrar.jsp.jsp</code>.
 * </p>
 *
 * <p><strong>Mapeo:</strong></p>
 * <ul>
 *   <li><code>/mostrar</code></li>
 * </ul>
 */
@WebServlet(urlPatterns = "/mostrar", loadOnStartup = 1)
public class MostrarServlet extends SpringServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("MostrarServlet ejecutándose para: " + req.getRequestURI());
        req.getRequestDispatcher("/views/mostrar.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        EmpleadoService service = getService(EmpleadoService.class);

        try {
            String dni = req.getParameter("dni").trim();

            try {
                EmpleadoDTO empleado = service.findById(dni);
                req.setAttribute("empleado", empleado);
                req.getRequestDispatcher("/views/mostrar.jsp").forward(req, resp);

            } catch (EntityNotFoundException e) {
                //req.setAttribute("errorMessage", e.getMessage());
                //req.getRequestDispatcher("/control/error").forward(req, resp);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}