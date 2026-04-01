import java.util.ArrayList;

public class Biblioteca {
    public String nombre;
    public ArrayList<Libro> libros;
    public ArrayList<Usuario> usuarios;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    public void agregarUnLibro(Libro libro) {
        libros.add(libro);
    }

    public void agregarVariosLibros(ArrayList<Libro> nuevosLibros) {
        libros.addAll(nuevosLibros);
    }

    public void darDeBajaUnLibro(Libro libro) {
        libros.remove(libro);
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Usuario buscarUsuarioPorSocio(int numeroSocio) {
        for (Usuario usuario : usuarios) {
            if (usuario.getNumeroSocio() == numeroSocio) {
                System.out.println("Usuario encontrado");
                return usuario;
            }
        }
        System.out.println("Usuario no encontrado");
        return null;
    }

    public void darDeBajaUsuario(Usuario usuario) {
        usuarios.remove(usuario);
    }

    public void mostrarUsuarios(){
        for (Usuario usuario : usuarios) {
            usuario.mostrarInformacion();
        }
    }

    public Libro buscarLibroPorNombre(String nombre) {
        for (Libro libro : libros) {
            if (libro.getNombre().equalsIgnoreCase(nombre)) {
                return libro;
            }
        }
        return null;
    }

    public Libro buscarLibroPorCodigo(int codigo) {
        for (Libro libro : libros) {
            if (libro.getCodigo() == codigo) {
                return libro;
            }
        }
        return null;
    }

    public Libro buscarLibrosPorAutor(String autor) {
        for (Libro libro : libros) {
            if (libro.getAutor().equalsIgnoreCase(autor)) {
                return libro;
            }
        }
        return null;
    }

    public void mostrarLibros() {
        for (Libro libro : libros) {
            libro.mostrarInformacion();
        }
    }

    //GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Libro> getLibros() {
        return libros;
    }

    public void setLibros(ArrayList<Libro> libros) {
        this.libros = libros;
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(ArrayList<Usuario> usuarios) {
        this.usuarios = usuarios;
    }
}
