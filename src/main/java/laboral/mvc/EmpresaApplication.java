package laboral.mvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

/**
 * <p>
 * Anotaciones de configuración de la clase principal de la aplicación:
 * </p>
 *
 * <ul>
 *     <li>{@link SpringBootApplication}: Marca esta clase como punto de entrada de Spring Boot,
 *     habilitando configuración automática, escaneo de componentes y soporte de Spring MVC.</li>
 *     
 *     <li>{@link ServletComponentScan}: Indica a Spring que escanee los servlets,
 *     filtros y listeners declarados mediante anotaciones en el paquete
 *     <code>laboral.mvc.controller</code>.</li>
 * </ul>
 */
@SpringBootApplication
@ServletComponentScan("laboral.mvc.controller")
public class EmpresaApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmpresaApplication.class, args);
    }
}
