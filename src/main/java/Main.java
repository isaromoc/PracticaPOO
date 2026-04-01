import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static Biblioteca biblioteca = new Biblioteca("Biblioteca Pública de Mendoza");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        Usuario usuario1 = new Usuario("Isabella Romo", 46164057, 14979);
        Usuario usuario2 = new Usuario("Ambar Gorgon", 1234567, 5454);
        Usuario usuario3 = new Usuario("Pablo Osorio", 1231234, 46657);

        LibroFisico libro1 = new LibroFisico(
                "Cien años de soledad",
                "Gabriel García Márquez",
                "Sudamericana",
                "Novela",
                TipoDeTapa.TAPA_DURA,
                155

        );

        LibroFisico libro2 = new LibroFisico(
                "El Hobbit",
                "J.R.R. Tolkien",
                "Minotauro",
                "Fantasía",
                TipoDeTapa.TAPA_BLANDA,
                123
        );

        LibroFisico libro3 = new LibroFisico(
                "1984",
                "George Orwell",
                "Debolsillo",
                "Ciencia ficción",
                TipoDeTapa.TAPA_DURA,
                1111
        );

        LibroFisico libro4 = new LibroFisico(
                "Orgullo y prejuicio",
                "Jane Austen",
                "Penguin Classics",
                "Romance",
                TipoDeTapa.TAPA_BLANDA,
                213
        );

        LibroDigital libro5 = new LibroDigital(
                "Clean Code",
                "Robert C. Martin",
                "Prentice Hall",
                "Programación",
                555,
                TipoDeArchivo.PDF
        );

        LibroDigital libro6 = new LibroDigital(
                "Harry Potter y la piedra filosofal",
                "J.K. Rowling",
                "Pottermore Publishing",
                "Fantasía",
                45647,
                TipoDeArchivo.EPUB
        );

        biblioteca.agregarUnLibro(libro1);
        biblioteca.agregarUnLibro(libro2);
        biblioteca.agregarUnLibro(libro3);
        biblioteca.agregarUnLibro(libro4);
        biblioteca.agregarUnLibro(libro5);
        biblioteca.agregarUnLibro(libro6);

        biblioteca.agregarUsuario(usuario1);
        biblioteca.agregarUsuario(usuario2);
        biblioteca.agregarUsuario(usuario3);

        /// SALIDA POR CONSOLA
        System.out.println("BIENVENIDO AL SISTEMA DE...\n" + biblioteca.getNombre());
        System.out.println("----------------\nIngrese su número de socio\n----------------\n");
        int socio = sc.nextInt();
        Usuario socioExiste = biblioteca.buscarUsuarioPorSocio(socio);

        if (socioExiste == null) {
            return;
        }

        int operacion;

        do {
            System.out.println("¿Qué operación desea realizar?");
            System.out.println("1. Pedir prestado un libro");
            System.out.println("2. Devolver un libro");
            System.out.println("3. Salir");
            operacion = sc.nextInt();

            switch (operacion) {
                case 1:
                    Libro libroPrestado = pedirPrestadoLibro();
                    if (libroPrestado != null) {
                        socioExiste.agregarPrestamo(libroPrestado);
                    }
                    break;
                case 2:
                    Libro libroDevuelto = devolverUnLibro(socioExiste);

                    if (libroDevuelto != null) {
                        socioExiste.devolverPrestamo(libroDevuelto);
                    }
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (operacion != 3);

        System.out.println("\n------------------------");
        System.out.println("¡Adiós " + socioExiste.getNombre() + "!");
        System.out.println("------------------------");
        socioExiste.mostrarPrestamos();
    }

    public static Libro pedirPrestadoLibro(){
        Scanner sc = new Scanner(System.in);

        System.out.println("-----------\n LISTA DE LIBROS\n-----------\n");
        biblioteca.mostrarLibros();
        System.out.println("\nIngrese el código del libro a pedir prestado.");
        int codigo = sc.nextInt();
        Libro libro = biblioteca.buscarLibroPorCodigo(codigo);
        if (libro != null){
            System.out.println("¡Libro prestado!");
            return libro;
        }
        return null;
    }

    public static Libro devolverUnLibro(Usuario socio) {
        Scanner sc = new Scanner(System.in);

        System.out.println("-----------\n LISTA DE TUS PRÉSTAMOS\n-----------\n");
        socio.mostrarPrestamos();
        System.out.println("\nIngrese el código del libro a devolver.");
        int codigo = sc.nextInt();

        Libro libro = biblioteca.buscarLibroPorCodigo(codigo);
        if (libro != null){
            System.out.println("¡Libro devuelto!");
            return libro;
        }
        return null;
    }
}
