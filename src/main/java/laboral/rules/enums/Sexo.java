package laboral.rules.enums;

import laboral.rules.exceptions.DatosNoCorrectosException;

/**
 * Representa los sexos posibles de un empleado o persona dentro del sistema.
 * <p>
 * Cada constante está asociada a un carácter que sirve para almacenamiento o
 * lectura de datos. La enumeración proporciona además un método de utilidad
 * {@link #fromChar(char)} para convertir un carácter en su valor de {@code Sexo}
 * correspondiente.
 * </p>
 *
 * <p><strong>Constantes:</strong></p>
 * <ul>
 *   <li>{@link #H} - Sexo masculino.</li>
 *   <li>{@link #M} - Sexo femenino.</li>
 * </ul>
 */
public enum Sexo {

    H('H'), M('M');

    public final char sex;

    Sexo(char sex) {
        this.sex = sex;
    }

    /**
     * Convierte un carácter en su valor de {@code Sexo} correspondiente.
     *
     * @param c Carácter a convertir ('H' o 'M').
     * @return Constante {@code Sexo} correspondiente al carácter.
     * @throws DatosNoCorrectosException si el carácter no es válido.
     */
    public static Sexo fromChar(char c) throws DatosNoCorrectosException {
        for (Sexo g : Sexo.values()) {
            if (g.sex == c) {
                return g;
            }
        }
        throw new DatosNoCorrectosException();
    }
}
