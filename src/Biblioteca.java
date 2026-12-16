import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private String nombre;
    private List<Libro> libros = new ArrayList<>();
    private List<Socio> socios = new ArrayList<>();
    private List<Prestamo> prestamos = new ArrayList<>();
    private List<Prestamo> historico = new ArrayList<>();

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    public void addLibro(Libro libro) {
        libros.add(libro);
    }

    public void addSocio(Socio socio) {
        socios.add(socio);
    }

    public Libro buscarPorTitulo(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo() == titulo) {
                return libro;
            }
        }
        return null;
    }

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
        int dias = calcularDias(prestamoEncontrado, hoy);
        double multa = 0;
        if (dias > Prestamo.DIAS_SIN_MULTA) {
            multa = (dias - Prestamo.DIAS_SIN_MULTA) * Prestamo.MULTA_POR_DIA;
            if (multa > Prestamo.MULTA_MAXIMA) {
                multa = Prestamo.MULTA_MAXIMA;
            }
        }
        prestamos.remove(prestamoEncontrado);
        historico.add(prestamoEncontrado);
        libro.setPrestado(false);
        System.out.println("Devolucion: " + libro.getTitulo() + " (" + dias + " dias) multa: " + multa);
        return multa;
    }

    private int calcularDias(Prestamo prestamo, int hoy) {
        return hoy - prestamo.getDiaInicio();
    }

    public boolean esNovedad(Libro libro) {
        return libro.getAnyo() >= Libro.ANYO_NOVEDAD;
    }

    public void informe(int hoy) {
        System.out.println("==============================");
        System.out.println("INFORME " + nombre + " - dia " + hoy);
        System.out.println("==============================");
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
        System.out.println("--- Prestamos activos ---");
        double multasPendientes = 0;
        for (Prestamo prestamo : prestamos) {
            int dias = calcularDias(prestamo, hoy);
            double multa = 0;
            if (dias > Prestamo.DIAS_SIN_MULTA) {
                multa = (dias - Prestamo.DIAS_SIN_MULTA) * Prestamo.MULTA_POR_DIA;
                if (multa > Prestamo.MULTA_MAXIMA) {
                    multa = Prestamo.MULTA_MAXIMA;
                }
            }
            multasPendientes = multasPendientes + multa;
            System.out.println(prestamo.getLibro().getTitulo() + " | " + prestamo.getSocio().getNombre() + " " + prestamo.getSocio().getApellidos()
                    + " | " + dias + " dias | multa: " + multa);
        }
        System.out.println("Multas pendientes: " + multasPendientes);
        System.out.println("--- Novedades disponibles ---");
        for (Libro libro : libros) {
            if (esNovedad(libro) && !libro.isPrestado()) {
                System.out.println(libro.getTitulo() + " (" + libro.getAutor() + ", " + libro.getAnyo() + ")");
            }
        }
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
        System.out.println("Devoluciones registradas: " + historico.size());
    }
}
