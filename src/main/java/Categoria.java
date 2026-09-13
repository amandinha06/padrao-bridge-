package padroesestruturais.bridge;

public abstract class Categoria {

    protected Genero genero;

    public Categoria(Genero genero) {
        this.genero = genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public abstract String nome();
}
