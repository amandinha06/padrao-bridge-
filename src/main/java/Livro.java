package padroesestruturais.bridge;

public class Livro extends Categoria{
    public  Livro(Genero genero){
        super(genero);
    }

    @Override
    public String nome(){
        return "Livro";
    }
}
