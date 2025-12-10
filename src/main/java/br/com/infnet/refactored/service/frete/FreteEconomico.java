package br.com.infnet.refactored.service;

public class FreteEconomico implements CalculadoraFrete {
    @Override
    public double calcularFrete(double peso) {
        return Math.max(0, (peso * 1.1) - 5);
    }

    @Override
    public String getNome() {
        return "Frete Econômico";
    }
}
