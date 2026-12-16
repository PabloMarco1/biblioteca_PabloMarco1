public class Contacto {

    private final String telefono;
    private final String email;

    public Contacto(String telefono, String email) {
        this.telefono = telefono;
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }
}
