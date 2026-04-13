import java.util.Scanner;

public class Libro {

    String titulo;
    String autor;
    int anio_publicacion;
    
    public Libro(String titulo, String autor, int anio_publicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio_publicacion = anio_publicacion;
    }

    public void mostrarInformacion() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año: " + anio_publicacion);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el titulo: ");
        String titulo = sc.nextLine();

        System.out.println("Ingrese el autor: ");
        String autor = sc.nextLine();

        System.out.println("Ingrese el anio de publicacion: ");
        int anio = sc.nextInt();

        Libro libro = new Libro(titulo, autor, anio);

        libro.mostrarInformacion();
    }
}