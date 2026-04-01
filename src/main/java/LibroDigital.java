public class LibroDigital extends Libro{
    private Enum<TipoDeArchivo> tipoDeArchivo;

    public LibroDigital(String nombre, String autor, String editorial, String genero, int codigo, Enum<TipoDeArchivo> tipoDeArchivo) {
        super(nombre, autor, editorial, genero, codigo);
        this.tipoDeArchivo = tipoDeArchivo;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Libro digital: " + getCodigo() + " - " + getNombre() + " - " + getAutor() + " - " + getEditorial() + " - " + getGenero() + " - TIPO DE ARCHIVO: " + getTipoDeArchivo());
    }

    // GETTERS Y SETTERS
    public Enum<TipoDeArchivo> getTipoDeArchivo() {
        return tipoDeArchivo;
    }

    public void setTipoDeArchivo(Enum<TipoDeArchivo> tipoDeArchivo) {
        this.tipoDeArchivo = tipoDeArchivo;
    }
}
