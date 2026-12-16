import java.util.ArrayList;
import java.util.List;

/**
 * Biblioteca con sus libros, sus socios, los préstamos que están activos
 * y las devoluciones que ya se han hecho.
 *
 * @author Pablo Marco Kenyon
 * @version 1.0
 */
public class Biblioteca {

    private String nombre;
    private List<Libro> libros = new ArrayList<>();
    private List<Socio> socios = new ArrayList<>();
    private List<Prestamo> prestamos = new ArrayList<>();
    private List<Prestamo> historico = new ArrayList<>();

    /**
     * Crea una biblioteca vacía, sin libros ni socios.
     *
     * @param nombre nombre de la biblioteca, que sale en el informe
     */
    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Añade un libro a la biblioteca.
     *
     * @param libro libro que se añade
     */
    public void addLibro(Libro libro) {
        libros.add(libro);
    }

    /**
     * Añade un socio a la biblioteca.
     *
     * @param socio socio que se añade
     */
    public void addSocio(Socio socio) {
        socios.add(socio);
    }

    /**
     * Busca un libro por su título. El título tiene que ser exactamente igual.
     *
     * @param titulo título que se busca
     * @return el libro con ese título, o null si no hay ninguno
     */
    public Libro buscarPorTitulo(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo().equals(titulo)) {
                return libro;
            }
        }
        return null;
    }

    /**
     * Presta un libro a un socio. No se presta si el libro ya está prestado
     * o si el socio ya tiene su máximo de libros. En esos casos se muestra
     * un mensaje de error.
     *
     * @param libro libro que se quiere prestar
     * @param socio socio que se lo lleva
     * @param dia   día del préstamo
     * @return true si se ha prestado y false si no se ha podido
     */
    public boolean prestar(Libro libro, Socio socio, int dia) {
        int prestamosDelSocio = 0;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getSocio().getDni().equals(socio.getDni())) {
                prestamosDelSocio++;
            }
        }
        if (libro.isPrestado()) {
            System.out.println("ERROR: " + libro.getTitulo() + " ya esta prestado");
            return false;
        }
        if (!(prestamosDelSocio < socio.maxPrestamos())) {
            System.out.println("ERROR: " + socio.getNombre() + " ha llegado al maximo de prestamos");
            return false;
        }
        libro.setPrestado(true);
        prestamos.add(new Prestamo(libro, socio, dia));
        System.out.println("Prestamo: " + libro.getTitulo() + " -> " + socio.getNombre() + " " + socio.getApellidos());
        return true;
    }

    /**
     * Devuelve un libro prestado y calcula su multa. El préstamo pasa al
     * histórico de devoluciones. Si el libro no estaba prestado se muestra
     * un mensaje de error.
     *
     * @param libro libro que se devuelve
     * @param hoy   día de la devolución
     * @return la multa en euros, o 0 si el libro no estaba prestado
     */
    public double devolver(Libro libro, int hoy) {
        Prestamo prestamoEncontrado = null;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getLibro() == libro) {
                prestamoEncontrado = prestamo;
            }
        }
        if (prestamoEncontrado == null) {
            System.out.println("ERROR: " + libro.getTitulo() + " no esta prestado");
            return 0;
        }
        int dias = prestamoEncontrado.calcularDias(hoy);
        double multa = Prestamo.calcularMulta(dias);
        prestamos.remove(prestamoEncontrado);
        historico.add(prestamoEncontrado);
        libro.setPrestado(false);
        System.out.println("Devolucion: " + libro.getTitulo() + " (" + dias + " dias) multa: " + multa);
        return multa;
    }

    /**
     * Muestra por pantalla el informe de la biblioteca en un día: cuántos libros
     * hay disponibles y prestados, los préstamos activos con su multa, las
     * novedades disponibles, cuántos socios son infantiles y adultos y
     * cuántas devoluciones se han hecho.
     *
     * @param hoy día del informe, que se usa para calcular las multas
     */
    public void informe(int hoy) {
        imprimirCabecera(hoy);
        imprimirLibros();
        imprimirPrestamos(hoy);
        imprimirNovedades();
        imprimirSocios();
        System.out.println("Devoluciones registradas: " + historico.size());
    }

    private void imprimirCabecera(int hoy) {
        System.out.println("==============================");
        System.out.println("INFORME " + nombre + " - dia " + hoy);
        System.out.println("==============================");
    }

    private void imprimirLibros() {
        int disponibles = 0;
        int prestados = 0;
        for (Libro libro : libros) {
            if (libro.isPrestado()) {
                prestados++;
            } else {
                disponibles++;
            }
        }
        System.out.println("Libros: " + libros.size() + " (disponibles: " + disponibles + ", prestados: " + prestados + ")");
    }

    private void imprimirPrestamos(int hoy) {
        System.out.println("--- Prestamos activos ---");
        double multasPendientes = 0;
        for (Prestamo prestamo : prestamos) {
            int dias = prestamo.calcularDias(hoy);
            double multa = Prestamo.calcularMulta(dias);
            multasPendientes = multasPendientes + multa;
            System.out.println(prestamo.getLibro().getTitulo() + " | " + prestamo.getSocio().getNombre() + " " + prestamo.getSocio().getApellidos()
                    + " | " + dias + " dias | multa: " + multa);
        }
        System.out.println("Multas pendientes: " + multasPendientes);
    }

    private void imprimirNovedades() {
        System.out.println("--- Novedades disponibles ---");
        for (Libro libro : libros) {
            if (libro.esNovedad() && !libro.isPrestado()) {
                System.out.println(libro.getTitulo() + " (" + libro.getAutor() + ", " + libro.getAnyo() + ")");
            }
        }
    }

    private void imprimirSocios() {
        System.out.println("--- Socios ---");
        int infantiles = 0;
        int adultos = 0;
        for (Socio socio : socios) {
            if (socio.getEdad() < Socio.EDAD_ADULTO) {
                infantiles++;
            } else {
                adultos++;
            }
        }
        System.out.println("Infantiles: " + infantiles + " | Adultos: " + adultos);
    }
}