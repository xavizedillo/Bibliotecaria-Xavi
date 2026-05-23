import java.awt.print.Book;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;


public class Bibliotecaria {

    private List<Libro> libros;

    public Bibliotecaria() {

        this.libros = new ArrayList<>();

    }

    public void addLibro(Libro libro) {

        libros.add(libro);

    }

    public Libro consultarLibros(String isbn) {
        for (Libro libro : libros) {

            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }

        }
        return null;
    }

    public List<Libro> consultarLibros() {
        return libros;
    }

    public void prestarLibro(String isbn) {
        Libro libro = consultarLibros(isbn);
        if (libro != null && libro.verificaDisponibilidad()) {
            libro.cambiarDisponibilidad(false);
            libro.setFechaDevolucion(LocalDate.now().plusDays(15));

        }else {
            System.out.println("Libro no disponible o encontrado");
        }
    }

    public void devolverLibro(String isbn, LocalDate fechaActual) {

        Libro libro = consultarLibros(isbn);
        if (libro != null && !libro.verificaDisponibilidad()) {

            libro.cambiarDisponibilidad(true);
            libro.setFechaDevolucion(null);
            System.out.println("Libro devuelto");



        }

    }

    public void aplicarMulta(){

        System.out.println("Multa Generada, se entrego fuera de plazo");

    }

}