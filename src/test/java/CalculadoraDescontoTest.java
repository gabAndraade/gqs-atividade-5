import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculadoraDescontoTest {

    private CalculadoraDesconto calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraDesconto();
    }

    @Test
    @DisplayName("Deve retornar valor integral para compras abaixo de R$ 100,00")
    void deveRetornarValorIntegralParaCompraAbaixoDeCem() {
        assertEquals(80.00, calculadora.calcularValorFinal(80.00), 0.001);
        assertEquals(99.99, calculadora.calcularValorFinal(99.99), 0.001);
    }

    @Test
    @DisplayName("Deve aplicar 5% de desconto para compras entre R$ 100,00 e R$ 499,99")
    void deveAplicarCincoPorCentoDeDesconto() {
        assertEquals(95.00, calculadora.calcularValorFinal(100.00), 0.001);
        assertEquals(190.00, calculadora.calcularValorFinal(200.00), 0.001);
        assertEquals(474.99, calculadora.calcularValorFinal(499.99), 0.005);
    }

    @Test
    @DisplayName("Deve aplicar 10% de desconto para compras a partir de R$ 500,00")
    void deveAplicarDezPorCentoDeDesconto() {
        assertEquals(450.00, calculadora.calcularValorFinal(500.00), 0.001);
        assertEquals(900.00, calculadora.calcularValorFinal(1000.00), 0.001);
    }

    @Test
    @DisplayName("Deve lançar IllegalArgumentException para valores negativos")
    void deveLancarExcecaoParaValorNegativo() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calcularValorFinal(-50.00);
        });
        assertEquals("O valor da compra não pode ser negativo.", exception.getMessage());
    }
}