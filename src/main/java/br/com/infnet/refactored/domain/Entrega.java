package br.com.infnet.refactored.domain;

import br.com.infnet.refactored.service.frete.CalculadoraFrete;

public class Entrega {
    private final String endereco;
    private final double peso;
    private final CalculadoraFrete tipoFrete;
    private final String destinatario;

    public Entrega(String endereco, double peso, CalculadoraFrete tipoFrete, String destinatario) {
        this.endereco = validarEndereco(endereco);
        this.peso = validarPeso(peso);
        this.tipoFrete = tipoFrete;
        this.destinatario = validarDestinatario(destinatario);
    }

    private String validarEndereco(String endereco) {
        if (endereco == null || endereco.length() < 8) throw new IllegalArgumentException("Endereço inválido.");
        return endereco;
    }

    private double validarPeso(double peso) {
        if (peso <= 0) throw new IllegalArgumentException("Peso inválido.");
        return peso;
    }

    private String validarDestinatario(String destinatario) {
        if (destinatario == null || destinatario.length() < 5 ||
                destinatario.split(" ").length < 2) throw new IllegalArgumentException("Nome" +
                " completo de destinatário inválido");

        return destinatario;
    }

    public String getEndereco() {
        return this.endereco;
    }

    public double getPeso() {
        return this.peso;
    }

    public CalculadoraFrete getTipoFrete() {
        return this.tipoFrete;
    }

    public String getDestinatario() {
        return this.destinatario;
    }
}
