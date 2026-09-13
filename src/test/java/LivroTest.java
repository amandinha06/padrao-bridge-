package padroesestruturais.bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LivroTest {

    @Test
    void deveRetornarLivroTerror(){
        Genero genero1 = new Terror();
        Livro livro1 = new Livro(genero1);

        assertEquals("Livro", livro1.nome());
        assertEquals("Terror",genero1.nomeGenero());
    }

    @Test
    void deveRetornarLivroRomance(){
        Genero genero2 = new Romance();
        Livro livro2 = new Livro(genero2);

        assertEquals("Livro", livro2.nome());
        assertEquals("Romance",genero2.nomeGenero());
    }

    @Test
    void deveRetornarLivroFiccao(){
        Genero genero3 = new Ficcao();
        Livro livro3 = new Livro(genero3);

        assertEquals("Livro", livro3.nome());
        assertEquals("Ficcao",genero3.nomeGenero());
    }

}
