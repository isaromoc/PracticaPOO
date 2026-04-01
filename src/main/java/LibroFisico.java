public class LibroFisico extends Libro{
    private Enum<TipoDeTapa> tipoDeTapa;

    public LibroFisico(String nombre, String autor, String editorial, String genero, Enum<TipoDeTapa> tipoDeTapa, int codigo) {
        super(nombre, autor, editorial, genero, codigo);
        this.tipoDeTapa = tipoDeTapa;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Libro físico: " + getCodigo() + " - " + getNombre() + " - " + getAutor() + " - " + getEditorial() + " - " + getGenero());
    }


    //GETTERS Y SETTERS
    public Enum<TipoDeTapa> getTipoDeTapa() {
        return tipoDeTapa;
    }

    public void setTipoDeTapa(Enum<TipoDeTapa> tipoDeTapa) {
        this.tipoDeTapa = tipoDeTapa;
    }

}
