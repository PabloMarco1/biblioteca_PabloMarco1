// Los números de Main son datos de ejemplo (años, días, edades), no reglas de la biblioteca:
// no se convierten en constantes y se suprime aquí el aviso de número mágico.
/**
 * Programa de prueba de la biblioteca. Crea libros y socios de ejemplo, hace
 * préstamos y devoluciones, busca un libro y muestra el informe.
 *
 * @author Pablo Marco Kenyon
 * @version 1.0
 */
@SuppressWarnings("MagicNumber")
public class Main {

    private static Biblioteca biblioteca;
    private static Libro quijote;
    private static Libro sombraDelViento;
    private static Libro manolitoGafotas;
    private static Libro dragonDeXabia;
    private static Libro codigoLimpio;
    private static Libro maresMarinaAlta;
    private static Socio ana;
    private static Socio leo;
    private static Socio nuria;

    /**
     * Ejecuta la prueba completa y muestra el informe del día 50.
     *
     * @param args no se usan
     */
    public static void main(String[] args) {
        biblioteca = new Biblioteca("Biblioteca Municipal de Xabia");

        crearLibros();

        crearSocios();

        realizarPrestamos();

        buscarLibro();

        biblioteca.informe(50);
    }

    private static void crearLibros() {
        quijote = new Libro("El Quijote", "Miguel de Cervantes", "978-84-376-0494-7", 1605);
        sombraDelViento = new Libro("La sombra del viento", "Carlos Ruiz Zafon", "978-84-08-04364-5", 2001);
        manolitoGafotas = new Libro("Manolito Gafotas", "Elvira Lindo", "978-84-204-4808-1", 1994);
        dragonDeXabia = new Libro("El dragon de Xabia", "Marta Sendra", "978-84-123-4567-0", 2025);
        codigoLimpio = new Libro("Codigo limpio", "Robert C. Martin", "978-84-415-3210-6", 2012);
        maresMarinaAlta = new Libro("Mares de la Marina Alta", "Pere Llorca", "978-84-999-0001-2", 2026);
        biblioteca.addLibro(quijote);
        biblioteca.addLibro(sombraDelViento);
        biblioteca.addLibro(manolitoGafotas);
        biblioteca.addLibro(dragonDeXabia);
        biblioteca.addLibro(codigoLimpio);
        biblioteca.addLibro(maresMarinaAlta);
    }

    private static void crearSocios() {
        ana = new Socio("Ana", "Garcia Pons", "11111111A", new Contacto("600111222", "ana@correo.es"), 34);
        leo = new Socio("Leo", "Marti Ferrer", "22222222B", new Contacto("600333444", "leo@correo.es"), 11);
        nuria = new Socio("Nuria", "Bolufer Vives", "33333333C", new Contacto("600555666", "nuria@correo.es"), 52);
        biblioteca.addSocio(ana);
        biblioteca.addSocio(leo);
        biblioteca.addSocio(nuria);
    }

    private static void realizarPrestamos() {
        double recaudado = 0;
        biblioteca.prestar(quijote, ana, 1);
        biblioteca.prestar(manolitoGafotas, leo, 5);
        biblioteca.prestar(quijote, nuria, 9);
        recaudado = recaudado + biblioteca.devolver(quijote, 20);
        biblioteca.prestar(codigoLimpio, ana, 22);
        biblioteca.prestar(dragonDeXabia, leo, 24);
        biblioteca.prestar(maresMarinaAlta, leo, 25);
        recaudado = recaudado + biblioteca.devolver(manolitoGafotas, 40);
        recaudado = recaudado + biblioteca.devolver(sombraDelViento, 41);
        System.out.println("Recaudado en multas: " + recaudado);
    }

    private static void buscarLibro() {
        Libro buscado = biblioteca.buscarPorTitulo("La sombra del viento");
        if (buscado != null) {
            System.out.println("Encontrado: " + buscado.getTitulo() + " de " + buscado.getAutor());
            biblioteca.prestar(buscado, nuria, 42);
        }
    }
}