public class Socio {

    public static final int EDAD_ADULTO = 14;
    public static final int MAX_PRESTAMOS_INFANTIL = 2;
    public static final int MAX_PRESTAMOS_ADULTO = 5;

    private String nombre;
    private String apellidos;
    private String dni;
    private String telefono;
    private String email;
    private int edad;

    public Socio(String nombre, String apellidos, String dni, Contacto contacto, int edad) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.telefono = contacto.getTelefono();
        this.email = contacto.getEmail();
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getDni() {
        return dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public int getEdad() {
        return edad;
    }

    public int maxPrestamos() {
        if (edad < EDAD_ADULTO) {
            return MAX_PRESTAMOS_INFANTIL;
        } else {
            return MAX_PRESTAMOS_ADULTO;
        }
    }
}
