package br.com.infnet.refactored.service.promocao;

import br.com.infnet.refactored.domain.Entrega;
import br.com.infnet.refactored.service.frete.FreteEconomico;
import br.com.infnet.refactored.service.frete.FreteExpresso;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PromocaoServiceTest {
    PromocaoService promocaoService = new PromocaoService();

    @Test
    void deveAplicarPromocaoAltoPeso() {
        Entrega entrega = new Entrega(
                "Rua dos bobos",
                12.0,
                new FreteEconomico(),
                "Fulano D'Tal"
        );

        double frete = promocaoService.calcularFretePromocional(entrega);

        assertEquals(7.10, frete, 0.01);
    }

    @Test
    void naoDeveAplicarPromocaoAltoPeso() {
        Entrega entrega = new Entrega(
                "Rua dos bobos",
                10.0,
                new FreteExpresso(),
                "Fulano D'Tal"
        );

        double frete = promocaoService.calcularFretePromocional(entrega);

        assertEquals(25.00, frete, 0.01);
    }
}
