public class CalculadoraDesconto {

    public double calcularValorFinal(double valorCompra) {
        if (valorCompra < 0) {
            throw new IllegalArgumentException("O valor da compra não pode ser negativo.");
        }

        if (valorCompra >= 500.00) {
            return valorCompra * 0.90; 
        } else if (valorCompra >= 100.00) {
            return valorCompra * 0.95; 
        }

        return valorCompra; 
    }
}