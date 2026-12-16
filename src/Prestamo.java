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

    // calcula la multa
    public double calc(int hoy) {
        int x = hoy - diaInicio;
        double m = 0;
        if (x > 15) {
            m = (x - 15) * 0.25;
            if (m > 5) {
                m = 5;
            }
        }
        return m;
    }
}
