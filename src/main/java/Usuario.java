import java.util.ArrayList;

public class Usuario {
    private String nombre;
    private int dni;
    private int numeroSocio;
    private ArrayList<Libro> prestamos;

    public Usuario(String nombre, int dni, int numeroSocio) {
        this.nombre = nombre;
        this.dni = dni;
        this.numeroSocio = numeroSocio;
        this.prestamos = new ArrayList<>();
    }

    public void agregarPrestamo(Libro libro) {
        prestamos.add(libro);
    }

    public void devolverPrestamo(Libro libro) {
        prestamos.remove(libro);
    }

    public void mostrarPrestamos() {
        if (prestamos.isEmpty()) {
            System.out.println("Cliente " + nombre + " no tiene libros prestados.");
        } else {
            System.out.println("Préstamos de " + nombre + ":");
            for (Libro libro : prestamos) {
                System.out.println("- " + libro.getCodigo() + " - " + libro.getNombre() + ", " + libro.getEditorial());
            }
        }
    }

    public void mostrarInformacion(){
        System.out.println("Nombre: " + nombre + "\n");
        System.out.println("Dni: " + dni + "\n");
        System.out.println("Socio N°: " + numeroSocio + "\n");
    }

    public void mostrarInformacionYPrestamos(){
        System.out.println("Nombre: " + nombre + "\n");
        System.out.println("Dni: " + dni + "\n");
        System.out.println("Socio N°: " + numeroSocio + "\n");
        System.out.println("PRÉSTAMOS\n");
        mostrarPrestamos();
    }

    //GETTERS Y SETTERS

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public int getNumeroSocio() {
        return numeroSocio;
    }

    public void setNumeroSocio(int numeroSocio) {
        this.numeroSocio = numeroSocio;
    }

    public ArrayList<Libro> getPrestamos() {
        return prestamos;
    }

    public void setPrestamos(ArrayList<Libro> prestamos) {
        this.prestamos = prestamos;
    }
}
