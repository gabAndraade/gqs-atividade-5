import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ClassificadorAlunoTest {

    private ClassificadorAluno classificador;

    @BeforeEach
    void setUp() {
        classificador = new ClassificadorAluno();
    }

    @Test
    @DisplayName("Deve retornar 'Aprovado' para nota >= 7 e frequência >= 75%")
    void deveRetornarAprovado() {
        assertEquals("Aprovado", classificador.classificar(8.0, 90.0));
        assertEquals("Aprovado", classificador.classificar(7.0, 75.0));
    }

    @Test
    @DisplayName("Deve retornar 'Recuperação' para nota entre 5.0 e 6.9 e frequência >= 75%")
    void deveRetornarRecuperacao() {
        assertEquals("Recuperação", classificador.classificar(6.0, 80.0));
        assertEquals("Recuperação", classificador.classificar(5.0, 75.0));
    }

    @Test
    @DisplayName("Deve retornar 'Reprovado por nota' para nota < 5.0 e frequência >= 75%")
    void deveRetornarReprovadoPorNota() {
        assertEquals("Reprovado por nota", classificador.classificar(4.0, 90.0));
        assertEquals("Reprovado por nota", classificador.classificar(4.9, 75.0));
    }

    @Test
    @DisplayName("Deve retornar 'Reprovado por frequência' para frequência < 75%, independente da nota")
    void deveRetornarReprovadoPorFrequencia() {
        assertEquals("Reprovado por frequência", classificador.classificar(9.0, 60.0));
        assertEquals("Reprovado por frequência", classificador.classificar(4.0, 74.9));
    }

    @Test
    @DisplayName("Deve lançar IllegalArgumentException para nota fora do intervalo 0 a 10")
    void deveLancarExcecaoParaNotaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> classificador.classificar(-1.0, 80.0));
        assertThrows(IllegalArgumentException.class, () -> classificador.classificar(10.1, 80.0));
    }

    @Test
    @DisplayName("Deve lançar IllegalArgumentException para frequência fora do intervalo 0 a 100")
    void deveLancarExcecaoParaFrequenciaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> classificador.classificar(8.0, -0.1));
        assertThrows(IllegalArgumentException.class, () -> classificador.classificar(8.0, 100.1));
    }
}