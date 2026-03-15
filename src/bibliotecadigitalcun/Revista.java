package bibliotecadigitalcun;

public class Revista extends MaterialBibliografico {
    private int numeroEdicion;
    private String mesPublicacion;

    public Revista(String titulo, String autor, int anioPublicacion, int numeroEdicion, String mesPublicacion) {
        super(titulo, autor, anioPublicacion);
        this.numeroEdicion = numeroEdicion;
        this.mesPublicacion = mesPublicacion;
    }

    @Override
    public void prestar() throws Exception {
        if (!disponible) throw new Exception("La revista ya está prestada");
        disponible = false;
    }

    @Override
    public void devolver() throws Exception {
        if (disponible) throw new Exception("La revista ya está disponible");
        disponible = true;
    }

    @Override
    public String getTipo() {
        return "Revista";
    }

    public int getNumeroEdicion() { return numeroEdicion; }
    public String getMesPublicacion() { return mesPublicacion; }
}