package br.com.infnet.refactored.service.frete;

public class FreteExpresso implements CalculadoraFrete {
    @Override
    public double calcularFrete(double peso) {
        if (peso <= 0.0) throw new IllegalArgumentException("Peso invalido");

        return (peso * 1.5) + 10;
    }

    @Override
    public String getNome() {
        return "Frete Expresso";
    }
}
