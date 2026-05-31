public class ClassificadorAluno {

    private static final double NOTA_MINIMA = 0.0;
    private static final double NOTA_MAXIMA = 10.0;
    private static final double FREQUENCIA_MINIMA = 0.0;
    private static final double FREQUENCIA_MAXIMA = 100.0;

    private static final double FREQUENCIA_CORTE_APROVACAO = 75.0;
    private static final double NOTA_CORTE_APROVACAO = 7.0;
    private static final double NOTA_CORTE_RECUPERACAO = 5.0;

    public String classificar(double notaFinal, double frequencia) {
        validarEntradas(notaFinal, frequencia);

        if (frequencia < FREQUENCIA_CORTE_APROVACAO) {
            return "Reprovado por frequência";
        }

        if (notaFinal >= NOTA_CORTE_APROVACAO) {
            return "Aprovado";
        } else if (notaFinal >= NOTA_CORTE_RECUPERACAO) {
            return "Recuperação";
        } else {
            return "Reprovado por nota";
        }
    }

    private void validarEntradas(double notaFinal, double frequencia) {
        if (notaFinal < NOTA_MINIMA || notaFinal > NOTA_MAXIMA) {
            throw new IllegalArgumentException("Nota final deve estar entre 0 e 10.");
        }
        if (frequencia < FREQUENCIA_MINIMA || frequencia > FREQUENCIA_MAXIMA) {
            throw new IllegalArgumentException("A frequência deve estar entre 0 e 100.");
        }
    }
}