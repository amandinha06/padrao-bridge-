package padroesestruturais.bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArtigoTest {

    @Test
    void deveRetornarArtigoTerror(){
        Genero genero1 = new Terror();
        Artigo artigo1 = new Artigo(genero1);

        assertEquals("Artigo", artigo1.nome());
        assertEquals("Terror", genero1.nomeGenero());
    }

    @Test
    void deveRetornarArtigoRomance(){
        Genero genero2 = new Romance();
        Artigo artigo2 = new Artigo(genero2);

        assertEquals("Artigo", artigo2.nome());
        assertEquals("Romance", genero2.nomeGenero());
    }

    @Test
    void deveRetornarArtigoFiccao(){
        Genero genero3 = new Ficcao();
        Artigo artigo3 = new Artigo(genero3);

        assertEquals("Artigo", artigo3.nome());
        assertEquals("Ficcao", genero3.nomeGenero());
    }
}
