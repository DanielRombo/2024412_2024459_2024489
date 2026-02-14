import calculatorjavafx.CalculatorLogic;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    // --- CASOS NORMAIS (4 Testes) ---
    @Test
    public void testSomaNormal() {
        assertEquals(8.0, CalculatorLogic.calcular(5.0, 3.0, 1), "5 + 3 deve ser 8");
    }

    @Test
    public void testSubtracaoNormal() {
        assertEquals(2.0, CalculatorLogic.calcular(5.0, 3.0, 2), "5 - 3 deve ser 2");
    }

    @Test
    public void testMultiplicacaoNormal() {
        assertEquals(15.0, CalculatorLogic.calcular(5.0, 3.0, 3), "5 * 3 deve ser 15");
    }

    @Test
    public void testDivisaoNormal() {
        assertEquals(2.5, CalculatorLogic.calcular(5.0, 2.0, 4), "5 / 2 deve ser 2.5");
    }

    // --- CASOS DE LIMITE (4 Testes) ---
    @Test
    public void testSomaComZero() {
        assertEquals(5.0, CalculatorLogic.calcular(5.0, 0.0, 1), "5 + 0 deve ser 5");
    }

    @Test
    public void testMultiplicacaoComZero() {
        assertEquals(0.0, CalculatorLogic.calcular(99.0, 0.0, 3), "Qualquer número vezes 0 é 0");
    }

    @Test
    public void testSubtracaoResultandoNegativo() {
        assertEquals(-5.0, CalculatorLogic.calcular(5.0, 10.0, 2), "5 - 10 deve ser -5");
    }

    @Test
    public void testDivisaoDeZeroPorNumero() {
        assertEquals(0.0, CalculatorLogic.calcular(0.0, 5.0, 4), "0 a dividir por qualquer número é 0");
    }

    // --- CASOS DE ERRO (2 Testes) ---
    @Test
    public void testDivisaoPorZero() {
        Exception exception = assertThrows(ArithmeticException.class, () -> {
            CalculatorLogic.calcular(10.0, 0.0, 4);
        });
        assertEquals("Divisão por zero não é permitida", exception.getMessage());
    }

    @Test
    public void testOperadorInvalido() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            CalculatorLogic.calcular(10.0, 5.0, 99);
        });
        assertEquals("Operador inválido", exception.getMessage());
    }
}