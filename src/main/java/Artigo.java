package padroesestruturais.bridge;

public class Artigo extends Categoria{
    public  Artigo(Genero genero){
        super(genero);
    }

    @Override
    public String nome(){
        return "Artigo";
    }
}
