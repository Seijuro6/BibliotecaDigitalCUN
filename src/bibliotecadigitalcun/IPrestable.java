package bibliotecadigitalcun;

public interface IPrestable {
    void prestar() throws Exception;
    void devolver() throws Exception;
    boolean isDisponible();
}