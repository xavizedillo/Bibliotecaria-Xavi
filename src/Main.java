import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Bibliotecaria bibliotecaria = new Bibliotecaria();

        Libro libro1 = new Libro("978-01", "Cien años de soledad");
        Libro libro2 = new Libro("978-02", "La tregua");

        miBiblioteca.agregarLibro(libro1);

    }

}