package bibliotecadigitalcun;

public class Main {
    public static void main(String[] args) {
        GestorBiblioteca gestor = new GestorBiblioteca();

        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "978-84-376-0494-7", 496);
        Revista revista1 = new Revista("National Geographic", "Varios", 2023, 5, "Mayo");

        gestor.agregarMaterial(libro1);
        gestor.agregarMaterial(revista1);

        System.out.println("--- Lista de Materiales ---");
        for (MaterialBibliografico m : gestor.listarMateriales()) {
            System.out.println(m);
        }

        System.out.println("\n--- Préstamo ---");
        if (gestor.prestarMaterial("Cien años de soledad")) {
            System.out.println("Préstamo exitoso");
        }

        System.out.println("\n--- Lista después del préstamo ---");
        for (MaterialBibliografico m : gestor.listarMateriales()) {
            System.out.println(m);
        }
    }
}
