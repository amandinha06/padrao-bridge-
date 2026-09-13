package padroesestruturais.bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RevistaTest {
    @Test
    void deveRetornarRevistaTerror(){
        Genero genero1 = new Terror();
        Revista revista1 = new Revista(genero1);

        assertEquals("Revista", revista1.nome());
        assertEquals("Terror",genero1.nomeGenero());
    }

    @Test
    void deveRetornarRevistaRomance(){
        Genero genero2 = new Romance();
        Revista revista2 = new Revista(genero2);

        assertEquals("Revista", revista2.nome());
        assertEquals("Romance",genero2.nomeGenero());
    }

    @Test
    void deveRetornarRevistaFiccao(){
        Genero genero3 = new Ficcao();
        Revista revista3 = new Revista(genero3);

        assertEquals("Revista", revista3.nome());
        assertEquals("Ficcao",genero3.nomeGenero());
    }
}
