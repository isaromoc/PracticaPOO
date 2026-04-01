public abstract class Libro {
    public String nombre;
    public String autor;
    public String editorial;
    public String genero;
    public int codigo;

    public Libro(String nombre, String autor, String editorial, String genero, int codigo) {
        this.nombre = nombre;
        this.autor = autor;
        this.editorial = editorial;
        this.codigo = codigo;
    }

    //Sobrecarga con editorial automática.
    public Libro(String nombre, String autor, String genero, int codigo) {
        this.nombre = nombre;
        this.autor = autor;
        this.editorial = "Editorial Desconocida";
        this.genero = genero;
        this.codigo = codigo;
    }

    public abstract void mostrarInformacion();

    // GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
}
