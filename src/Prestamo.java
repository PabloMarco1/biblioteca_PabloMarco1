public class Prestamo {

    private Libro libro;
    private Socio socio;
    private int diaInicio;

    public Prestamo(Libro libro, Socio socio, int diaInicio) {
        this.libro = libro;
        this.socio = socio;
        this.diaInicio = diaInicio;
    }

    public Libro getLibro() {
        return libro;
    }

    public Socio getSocio() {
        return socio;
    }

    public int getDiaInicio() {
        return diaInicio;
    }
}
