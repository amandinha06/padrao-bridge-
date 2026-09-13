package padroesestruturais.bridge;

public class Revista extends Categoria{
    public  Revista(Genero genero){
        super(genero);
    }

    @Override
    public String nome(){
        return "Revista";
    }
}
