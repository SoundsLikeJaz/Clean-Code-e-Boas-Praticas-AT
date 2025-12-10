package br.com.infnet.refactored.service.frete;

public class FreteEconomico implements CalculadoraFrete {
    @Override
    public double calcularFrete(double peso) {
        if (peso <= 0.0) throw new IllegalArgumentException("Peso invalido");

        return Math.max(0, (peso * 1.1) - 5);
    }

    @Override
    public String getNome() {
        return "Frete Econômico";
    }
}
