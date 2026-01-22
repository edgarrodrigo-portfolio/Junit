package test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class test_utilitats {

    
    @Test
    void testSuma() {
        assertEquals(5, utilitats.suma(2, 3), "La suma de 2 i 3 hauria de ser 5");
    }

    @Test
    void testResta() {
        assertEquals(7, utilitats.resta(10, 3), "10 - 3 hauria de ser 7");
        assertEquals(-7, utilitats.resta(3, 10), "3 - 10 hauria de ser -7");
        assertEquals(0, utilitats.resta(0, 0), "0 - 0 hauria de ser 0");
    }

    @Test
    void testEsParell() {
        assertTrue(utilitats.esParell(10), "10 és parell");
        assertFalse(utilitats.esParell(7), "7 no és parell");
    }

    @Test
    void testEsPositiu() {
        assertTrue(utilitats.esPositiu(1), "1 és positiu");
        assertFalse(utilitats.esPositiu(0), "0 no és positiu");
        assertFalse(utilitats.esPositiu(-1), "-1 no és positiu");
    }

    @Test
    void testDivideix() {
        assertEquals(2, utilitats.divideix(10, 5), "10 / 5 hauria de ser 2");
        assertThrows(IllegalArgumentException.class, () -> utilitats.divideix(10, 0));
    }

    @Test
    void testDivideixMissatgeExcepcio() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            utilitats.divideix(10, 0);
        });
        assertEquals("No es pot dividir per zero", ex.getMessage());
    }

    @Test
    void testSaluda() {
        assertNull(utilitats.saludaSiNomValid(null), "Nom null retorna null");
        assertNull(utilitats.saludaSiNomValid("   "), "Nom buit retorna null");
        assertEquals("Hola, Cristian!", utilitats.saludaSiNomValid("Cristian"), "Nom vàlid retorna saludo correcte");
    }

    @Test
    void testArrelQuadradaEntera() {
        assertEquals(3, utilitats.arrelQuadradaEntera(9));
        assertEquals(0, utilitats.arrelQuadradaEntera(0));
        assertThrows(ArithmeticException.class, () -> utilitats.arrelQuadradaEntera(-1));
    }

    @Test
    void testArrelQuadradaMissatgeExcepcio() {
        ArithmeticException ex = assertThrows(ArithmeticException.class, () -> {
            utilitats.arrelQuadradaEntera(-1);
        });
        assertEquals("No existeix arrel quadrada entera de negatius", ex.getMessage());
    }

    @Test
    void testTrobaInicial() {
        assertNull(utilitats.trobaInicial(null), "Null retorna null");
        assertNull(utilitats.trobaInicial(" "), "Buit retorna null");
        assertEquals("J", utilitats.trobaInicial("Java"), "La inicial de 'Java' és J");
        assertEquals("h", utilitats.trobaInicial(" hola"), "La inicial de ' hola' és h");
    }
}

