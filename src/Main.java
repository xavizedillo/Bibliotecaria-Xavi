import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Bibliotecaria miBibliotecaria = new Bibliotecaria();

        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        int opcion;

        miBibliotecaria.addLibro(new Libro("111", "Rayuela"));
        miBibliotecaria.addLibro(new Libro("222", "La Tregua"));

        while (!salir) {

            System.out.println("\n--- SISTEMA DE BIBLIOTECA ---");
            System.out.println("1. Registrar nuevo libro");
            System.out.println("2. Consultar libros");
            System.out.println("3. Consultar disponibilidad");
            System.out.println("4. Prestar libro");
            System.out.println("5. Devolver libro");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("ISBN");
                    String isbn = sc.nextLine();
                    System.out.println("Titulo");
                    String titulo = sc.nextLine();
                    miBibliotecaria.addLibro(new Libro(isbn, titulo));
                    System.out.println("Libro registrado");
                    break;

                 case 2:
                     System.out.println("Listado completo de libros");
                     List<Libro> todosLosLibros = miBibliotecaria.consultarLibros();

                     if (todosLosLibros.isEmpty()) {
                         System.out.println("Libros no registrados");
                 } else {
                         for  (Libro libr : todosLosLibros) {
                             libr.mostrarInfo();
                         }
                     }
                     break;

                case 3:
                    System.out.println("ISBNa a consultar");
                    String isbnBusqueda = sc.nextLine();
                    Libro lib = miBibliotecaria.consultarLibros(isbnBusqueda);
                    if (lib != null) lib.mostrarInfo();
                    else System.out.println("Libro no encontrado");
                    break;

                case 4:
                    System.out.println("ISBN para prestamo");
                    String isbnPrestamo = sc.nextLine();
                    miBibliotecaria.prestarLibro(isbnPrestamo);
                    System.out.println("Libro para prestamo");
                    break;

                case 5:
                    System.out.println("ISBN para devolucion");
                    String isbnDevolucion = sc.nextLine();
                    miBibliotecaria.devolverLibro(isbnDevolucion,LocalDate.now());
                    break;

                case 6:
                    salir = true;
                    System.out.println("Bibliotecaria finalizado");
                    break;

                default:
                    System.out.println("Opcion no valida");

            }

        }
        sc.close();
    }

}