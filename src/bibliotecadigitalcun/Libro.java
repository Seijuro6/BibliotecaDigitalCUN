package bibliotecadigitalcun;

public class Libro extends MaterialBibliografico {
    private String isbn;
    private int numeroPaginas;

    public Libro(String titulo, String autor, int anioPublicacion, String isbn, int numeroPaginas) {
        super(titulo, autor, anioPublicacion);
        this.isbn = isbn;
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public void prestar() throws Exception {
        if (!disponible) throw new Exception("El libro ya está prestado");
        disponible = false;
    }

    @Override
    public void devolver() throws Exception {
        if (disponible) throw new Exception("El libro ya está disponible");
        disponible = true;
    }

    @Override
    public String getTipo() {
        return "Libro";
    }

    public String getIsbn() { return isbn; }
    public int getNumeroPaginas() { return numeroPaginas; }
}