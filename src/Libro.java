/**
 * Libro de la biblioteca. Guarda sus datos y si ahora mismo está prestado.
 *
 * @author Pablo Marco Kenyon
 * @version 1.0
 */
public class Libro {

    /** Año a partir del cual un libro se considera novedad. */
    public static final int ANYO_NOVEDAD = 2025;

    private String titulo;
    private String autor;
    private String isbn;
    private int anyo;
    private boolean prestado;

    /**
     * Crea un libro nuevo. Al crearlo no está prestado.
     *
     * @param titulo título del libro
     * @param autor  autor del libro
     * @param isbn   código ISBN del libro
     * @param anyo   año de publicación
     */
    public Libro(String titulo, String autor, String isbn, int anyo) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anyo = anyo;
        this.prestado = false;
    }

    /**
     * Devuelve el título del libro.
     *
     * @return el título
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Devuelve el autor del libro.
     *
     * @return el autor
     */
    public String getAutor() {
        return autor;
    }

    /**
     * Devuelve el ISBN del libro.
     *
     * @return el ISBN
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Devuelve el año de publicación.
     *
     * @return el año
     */
    public int getAnyo() {
        return anyo;
    }

    /**
     * Dice si el libro es una novedad, es decir, si es de 2025 o posterior.
     *
     * @return true si es novedad y false si no
     */
    public boolean esNovedad() {
        return anyo >= ANYO_NOVEDAD;
    }

    /**
     * Dice si el libro está prestado ahora mismo.
     *
     * @return true si está prestado y false si está disponible
     */
    public boolean isPrestado() {
        return prestado;
    }

    /**
     * Marca el libro como prestado o como disponible.
     *
     * @param prestado true para marcarlo como prestado y false para disponible
     */
    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }
}