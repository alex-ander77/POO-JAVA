class Estudiante {

    private String nombre;
    private double nota;

    // Setter
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNota(double nota) {
        if (nota >= 0 && nota <= 10) {
            this.nota = nota;
        } else {
            System.out.println("Nota inválida");
        }
    }

    // Getter
    public String getNombre() {
        return nombre;
    }

    public double getNota() {
        return nota;
    }

    // Método propio
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Nota: " + nota);
    }
}