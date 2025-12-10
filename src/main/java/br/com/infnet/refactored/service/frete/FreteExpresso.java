package br.com.infnet.refactored.service;

public class FreteExpresso implements CalculadoraFrete {
    @Override
    public double calcularFrete(double peso) {
        return (peso * 1.5) + 10;
    }

    @Override
    public String getNome() {
        return "Frete Expresso";
    }
}
