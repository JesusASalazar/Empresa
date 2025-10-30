package laboral.mvc.controller.context;

import jakarta.servlet.http.HttpServlet;
import laboral.mvc.model.service.LaboralService;
import jakarta.servlet.annotation.WebServlet;
import org.springframework.web.context.support.WebApplicationContextUtils;

/**
 * <p>
 * Esta clase surge como solución al problema de inicialización antes del contexto de Spring por el uso de
 * la propiedad <code>loadOnStartup = 1</code> en los {@link WebServlet}
 * </p>
 *
 * <p>
 * Mediante el método {@link #getService(Class)}, los servlets que extienden esta clase pueden obtener
 * instancias de servicios gestionados por Spring de manera segura y dinámica, evitando errores de
 * inyección y asegurando que el contexto de Spring ya se encuentre disponible.
 * </p>
 */
public abstract class SpringServlet extends HttpServlet {

    /**
     * @param <S> Tipo del servicio solicitado, el cual debe extender de {@link LaboralService}.
     * @param serviceClass Clase del servicio que se desea obtener.
     * @return Instancia del tipo <code>serviceClass</code>.
     */
    protected <S extends LaboralService> S getService(Class<S> serviceClass) {
        return WebApplicationContextUtils
                .getRequiredWebApplicationContext(getServletContext())
                .getBean(serviceClass);
    }
}
