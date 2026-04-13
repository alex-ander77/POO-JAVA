public class Producto {

    String nombre;
    double precio;
    int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public Producto() {
        this.nombre = "Producto genérico";
        this.precio = 10.0;
        this.cantidad = 1;
    }

    public Producto(boolean vacio) {
        // vacío
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        Producto p1 = new Producto("Laptop", 1200.50, 5);

        Producto p2 = new Producto();

        Producto p3 = new Producto(true);

        p1.mostrarInformacion();
        p2.mostrarInformacion();
        p3.mostrarInformacion();
    }
}