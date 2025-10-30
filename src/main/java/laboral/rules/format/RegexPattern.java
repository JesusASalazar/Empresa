package laboral.rules.format;
/**
 * Contenedor de patrones y constantes de validación utilizados en la aplicación.
 * <p>
 * Esta clase proporciona expresiones regulares y otros patrones de referencia para
 * validar datos. Es <code>final</code> y tiene un constructor privado
 * para evitar instanciación, funcionando únicamente como colección de constantes.
 * </p>
 */
public final class RegexPattern {

    /** Constructor privado para evitar instanciación. */
    private RegexPattern(){};

    public static final String DNI = "^[A-Z]?[0-9]{8}[A-Z]$";
    public static final String SEX = "^[H|M]$";
}
