/**
 * Préstamo de un libro a un socio. Guarda qué libro es, quién lo tiene
 * y el día en que empezó el préstamo.
 *
 * @author Pablo Marco Kenyon
 * @version 1.0
 */
public class Prestamo {

    /** Días que se puede tener un libro sin pagar multa. */
    public static final int DIAS_SIN_MULTA = 15;
    /** Euros que se pagan por cada día de retraso a partir del día 15. */
    public static final double MULTA_POR_DIA = 0.25;
    /** Multa máxima en euros. Aunque haya muchos días de retraso, nunca se paga más. */
    public static final double MULTA_MAXIMA = 5;

    private Libro libro;
    private Socio socio;
    private int diaInicio;

    /**
     * Crea un préstamo nuevo.
     *
     * @param libro     libro que se presta
     * @param socio     socio que se lleva el libro
     * @param diaInicio día en que empieza el préstamo
     */
    public Prestamo(Libro libro, Socio socio, int diaInicio) {
        this.libro = libro;
        this.socio = socio;
        this.diaInicio = diaInicio;
    }

    /**
     * Devuelve el libro prestado.
     *
     * @return el libro de este préstamo
     */
    public Libro getLibro() {
        return libro;
    }

    /**
     * Devuelve el socio que tiene el libro.
     *
     * @return el socio de este préstamo
     */
    public Socio getSocio() {
        return socio;
    }

    /**
     * Devuelve el día en que empezó el préstamo.
     *
     * @return el día de inicio
     */
    public int getDiaInicio() {
        return diaInicio;
    }

    /**
     * Calcula cuántos días lleva prestado el libro. Es el día de hoy menos
     * el día de inicio.
     *
     * @param hoy día actual
     * @return los días que lleva prestado
     */
    public int calcularDias(int hoy) {
        return hoy - diaInicio;
    }

    /**
     * Calcula la multa según los días que ha estado prestado el libro.
     * Si son 15 días o menos no hay multa. A partir de ahí se pagan 0,25 euros
     * por cada día de más, con un máximo de 5 euros.
     *
     * @param dias días que ha estado prestado el libro
     * @return la multa en euros, entre 0 y 5
     */
    public static double calcularMulta(int dias) {
        double multa = 0;
        if (dias > DIAS_SIN_MULTA) {
            multa = (dias - DIAS_SIN_MULTA) * MULTA_POR_DIA;
            if (multa > MULTA_MAXIMA) {
                multa = MULTA_MAXIMA;
            }
        }
        return multa;
    }
}