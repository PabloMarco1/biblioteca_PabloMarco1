/**
 * Datos de contacto de un socio: el teléfono y el email.
 *
 * @author Pablo Marco Kenyon
 * @version 1.0
 */
public class Contacto {

    private final String telefono;
    private final String email;

    /**
     * Crea los datos de contacto.
     *
     * @param telefono número de teléfono
     * @param email    correo electrónico
     */
    public Contacto(String telefono, String email) {
        this.telefono = telefono;
        this.email = email;
    }

    /**
     * Devuelve el teléfono.
     *
     * @return el número de teléfono
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Devuelve el email.
     *
     * @return el correo electrónico
     */
    public String getEmail() {
        return email;
    }
}