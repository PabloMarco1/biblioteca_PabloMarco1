/**
 * Socio de la biblioteca. Puede ser infantil o adulto según su edad,
 * y eso cambia cuántos libros puede tener a la vez.
 *
 * @author Pablo Marco Kenyon
 * @version 1.0
 */
public class Socio {

    /** Edad a partir de la cual un socio es adulto. Por debajo es infantil. */
    public static final int EDAD_ADULTO = 14;
    /** Número máximo de libros que puede tener a la vez un socio infantil. */
    public static final int MAX_PRESTAMOS_INFANTIL = 2;
    /** Número máximo de libros que puede tener a la vez un socio adulto. */
    public static final int MAX_PRESTAMOS_ADULTO = 5;

    private String nombre;
    private String apellidos;
    private String dni;
    private String telefono;
    private String email;
    private int edad;

    /**
     * Crea un socio nuevo.
     *
     * @param nombre    nombre del socio
     * @param apellidos apellidos del socio
     * @param dni       DNI del socio
     * @param contacto  teléfono y email del socio
     * @param edad      edad en años
     */
    public Socio(String nombre, String apellidos, String dni, Contacto contacto, int edad) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.telefono = contacto.getTelefono();
        this.email = contacto.getEmail();
        this.edad = edad;
    }

    /**
     * Devuelve el nombre del socio.
     *
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve los apellidos del socio.
     *
     * @return los apellidos
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * Devuelve el DNI del socio.
     *
     * @return el DNI
     */
    public String getDni() {
        return dni;
    }

    /**
     * Devuelve el teléfono del socio.
     *
     * @return el teléfono
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Devuelve el email del socio.
     *
     * @return el email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Devuelve la edad del socio.
     *
     * @return la edad en años
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Dice cuántos libros puede tener prestados a la vez. Un socio menor de 14
     * años puede tener 2 y un adulto puede tener 5.
     *
     * @return el máximo de préstamos a la vez
     */
    public int maxPrestamos() {
        if (edad < EDAD_ADULTO) {
            return MAX_PRESTAMOS_INFANTIL;
        } else {
            return MAX_PRESTAMOS_ADULTO;
        }
    }
}