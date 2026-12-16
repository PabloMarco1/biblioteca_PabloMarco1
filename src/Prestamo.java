public class Prestamo {

    public static final int DIAS_SIN_MULTA = 15;
    public static final double MULTA_POR_DIA = 0.25;
    public static final double MULTA_MAXIMA = 5;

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

    public int calcularDias(int hoy) {
        return hoy - diaInicio;
    }
}
