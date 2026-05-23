import java.time.LocalDate;
public class Libro {

    private String isbn;
    private String titulo;
    private boolean disponible;
    private LocalDate fechaDevolucion;



    public Libro(String isbn, String titulo) {

    this.isbn = isbn;
    this.titulo = titulo;
    this.disponible = true;
    this.fechaDevolucion = null;

        }

    public boolean verificaDisponibilidad() {
        return this.disponible;
    }

    public void mostrarInfo() {
        System.out.println("ISBN: " + isbn + " | Título: " + titulo +
                " | Disponible: " + (disponible ? "Sí" : "No") +
                " | Devuelve: " + (fechaDevolucion != null ? fechaDevolucion : "N/A"));
    }

    public void cambiarDisponibilidad(boolean estado) {
        this.disponible = estado;
    }

    public String getIsbn() { return isbn; }
    public void setFechaDevolucion(LocalDate fecha) { this.fechaDevolucion = fecha; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }


}



