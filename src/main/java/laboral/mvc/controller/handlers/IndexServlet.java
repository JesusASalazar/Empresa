package laboral.mvc.controller.handlers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet encargado de manejar las solicitudes de las rutas principales del sitio.
 *
 * <p>
 * Su función principal es redirigir hacia la vista <code>index.jsp</code>.
 * Al ser cargado con prioridad (<code>loadOnStartup = 1</code>), el Servlet
 * inicia antes del contexto de Spring, permitiendo el uso de Servlets con
 * <code>@WebServlet</code> en lugar de los controladores <code>@Controller</code> de Spring.
 * </p>
 *
 * <p><strong>Mapeos:</strong></p>
 * <ul>
 *   <li><code>""</code></li>
 *   <li><code>/index</code></li>
 * </ul>
*/
@WebServlet(urlPatterns = { "", "/index" }, loadOnStartup = 1 )
public class IndexServlet extends HttpServlet {

    /**
     * Redirige a <code>index.jsp</code>.
     *
     * @param req  solicitud HTTP del cliente
     * @param resp respuesta HTTP al cliente
     * @throws ServletException si ocurre un error en el reenvío
     * @throws IOException      si ocurre un error de E/S
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("IndexServlet ejecutándose para: " + req.getRequestURI());
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}