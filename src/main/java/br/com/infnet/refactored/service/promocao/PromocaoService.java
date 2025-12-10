package br.com.infnet.refactored.service.promocao;

import br.com.infnet.refactored.domain.Entrega;

import java.util.List;

public class PromocaoService {
    private final List<RegraDePromocao> promocoes;

    public PromocaoService() {
        this.promocoes = List.of(
                new PromocaoAltoPeso()
        );
    }

    public double calcularFretePromocional(Entrega entrega) {
        double pesoAjustado = aplicarPromocoes(entrega);
        return entrega.getTipoFrete().calcularFrete(pesoAjustado);
    }

    private double aplicarPromocoes(Entrega entrega) {
        return promocoes.stream()
                .filter(regra -> regra.aplicavel(entrega))
                .mapToDouble(regra -> regra.aplicar(entrega))
                .reduce((peso1, peso2) -> peso2)
                .orElse(entrega.getPeso());
    }
}
