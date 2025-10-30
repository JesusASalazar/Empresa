package laboral.mvc.controller.handlers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet encargado de gestionar las solicitudes del menú principal de la aplicación.
 * <p>
 * Este Servlet interpreta el parámetro <code>opcion</code> recibido desde
 * la vista <code>index.jsp</code>, que funciona como un menú.
 * En función de dicho valor, redirige la solicitud hacia los Servlets correspondientes.
 * </p>
 *
 * <p><strong>Mapeo:</strong></p>
 * <ul>
 *   <li><code>/menu</code></li>
 * </ul>
 *
 * <p><strong>Opciones válidas:</strong></p>
 * <ul>
 *   <li><code>listar</code>  Redirige a <code>/listar</code></li>
 *   <li><code>mostrar</code>  Redirige a <code>/mostrar</code></li>
 *   <li><code>modificar</code>  Redirige a <code>/modificar</code></li>
 *   <li><em>cualquier otro valor o nulo</em>  Redirige a <code>index.jsp</code></li>
 * </ul>
 */
@WebServlet(description = "Controlador principal del menú", urlPatterns = { "/menu" }, loadOnStartup = 1)
public class MenuServlet extends HttpServlet {

    /**
     * Procesa solicitudes del index.jsp.
     * <p>
     * Evalúa el parámetro <code>opcion</code> y redirige la petición al
     * recurso o controlador correspondiente. Si el parámetro no está presente
     * o no coincide con una opción válida, redirige a <code>index.jsp</code>.
     * </p>
     *
     * @param request  solicitud HTTP del cliente
     * @param response respuesta HTTP al cliente
     * @throws ServletException si ocurre un error durante el reenvío
     * @throws IOException      si ocurre un error de entrada o salida
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcion");
        System.out.println("Opción seleccionada: " + opcion);

        if (opcion == null) {
            // Si no hay parámetro, vuelve al índice
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }

        switch (opcion) {
            case "listar":
                request.getRequestDispatcher("/listar").forward(request, response);
                break;

            case "mostrar":
                request.getRequestDispatcher("/mostrar").forward(request, response);
                break;

            case "modificar":
                request.getRequestDispatcher("/modificar").forward(request, response);
                break;

            default:
                System.out.println("Opción no válida: " + opcion);
                request.getRequestDispatcher("/index.jsp").forward(request, response);
                break;
        }
    }

     @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response); // Reutilizamos la misma lógica
    }
}
