package bibliotecadigitalcun;

public abstract class MaterialBibliografico implements IPrestable {
    protected String titulo;
    protected String autor;
    protected int anioPublicacion;
    protected boolean disponible;

    public MaterialBibliografico(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.disponible = true;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnioPublicacion() { return anioPublicacion; }
    public boolean isDisponible() { return disponible; }

    public abstract String getTipo();

    @Override
    public String toString() {
        return getTipo() + ": " + titulo + " - " + autor + " (" + anioPublicacion + ") - "
                + (disponible ? "Disponible" : "Prestado");
    }
}

