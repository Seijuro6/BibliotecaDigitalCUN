package bibliotecadigitalcun;

import java.util.ArrayList;
import java.util.List;

public class GestorBiblioteca {
    private List<MaterialBibliografico> materiales;

    public GestorBiblioteca() {
        materiales = new ArrayList<>();
        cargarDeArchivo(); // Carga los datos existentes al crear el gestor
    }

    public void agregarMaterial(MaterialBibliografico material) {
        materiales.add(material);
        System.out.println("Material agregado: " + material.getTitulo());
    }

    public List<MaterialBibliografico> listarMateriales() {
        return new ArrayList<>(materiales);
    }

    public MaterialBibliografico buscarPorTitulo(String titulo) {
        for (MaterialBibliografico m : materiales) {
            if (m.getTitulo().equalsIgnoreCase(titulo)) {
                return m;
            }
        }
        return null;
    }

    public boolean prestarMaterial(String titulo) {
        MaterialBibliografico m = buscarPorTitulo(titulo);
        if (m != null) {
            try {
                m.prestar();
                return true;
            } catch (Exception e) {
                System.out.println("Error al prestar: " + e.getMessage());
                return false;
            }
        }
        return false;
    }

    public boolean devolverMaterial(String titulo) {
        MaterialBibliografico m = buscarPorTitulo(titulo);
        if (m != null) {
            try {
                m.devolver();
                return true;
            } catch (Exception e) {
                System.out.println("Error al devolver: " + e.getMessage());
                return false;
            }
        }
        return false;
    }
    // Método para guardar los materiales en un archivo
    public void guardarEnArchivo() {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter("biblioteca.txt"))) {
            for (MaterialBibliografico m : materiales) {
                // Guardamos según el tipo
                if (m instanceof Libro) {
                    Libro l = (Libro) m;
                    writer.println("LIBRO;" + l.getTitulo() + ";" + l.getAutor() + ";" + 
                                  l.getAnioPublicacion() + ";" + l.getIsbn() + ";" + 
                                  l.getNumeroPaginas() + ";" + l.isDisponible());
                } else if (m instanceof Revista) {
                    Revista r = (Revista) m;
                    writer.println("REVISTA;" + r.getTitulo() + ";" + r.getAutor() + ";" + 
                                  r.getAnioPublicacion() + ";" + r.getNumeroEdicion() + ";" + 
                                  r.getMesPublicacion() + ";" + r.isDisponible());
                }
            }
            System.out.println("Datos guardados correctamente en biblioteca.txt");
        } catch (java.io.IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    // Método para cargar los materiales desde el archivo
    public void cargarDeArchivo() {
        materiales.clear(); // Limpiamos la lista actual
        java.io.File archivo = new java.io.File("biblioteca.txt");

        if (!archivo.exists()) {
            System.out.println("No hay archivo previo, comenzando con lista vacía");
            return;
        }

        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(";");

                if (partes[0].equals("LIBRO")) {
                    // LIBRO;Titulo;Autor;Año;ISBN;Paginas;Disponible
                    Libro libro = new Libro(partes[1], partes[2], 
                                           Integer.parseInt(partes[3]), 
                                           partes[4], 
                                           Integer.parseInt(partes[5]));
                    // Restaurar estado de disponibilidad
                    if (!Boolean.parseBoolean(partes[6])) {
                        try { libro.prestar(); } catch (Exception e) {}
                    }
                    materiales.add(libro);

                } else if (partes[0].equals("REVISTA")) {
                    // REVISTA;Titulo;Autor;Año;Edicion;Mes;Disponible
                    Revista revista = new Revista(partes[1], partes[2], 
                                                 Integer.parseInt(partes[3]), 
                                                 Integer.parseInt(partes[4]), 
                                                 partes[5]);
                    // Restaurar estado de disponibilidad
                    if (!Boolean.parseBoolean(partes[6])) {
                        try { revista.prestar(); } catch (Exception e) {}
                    }
                    materiales.add(revista);
                }
            }
            System.out.println("Datos cargados correctamente desde biblioteca.txt");
        } catch (java.io.IOException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error en el formato del archivo: " + e.getMessage());
        }
    }
}
