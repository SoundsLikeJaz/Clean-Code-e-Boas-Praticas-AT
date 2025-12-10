package br.com.infnet.refactored.service;

public class FretePadrao implements CalculadoraFrete {
    @Override
    public double calcularFrete(double peso) {
        return peso * 1.2;
    }

    @Override
    public String getNome() {
        return "Frete Padrão";
    }
}
