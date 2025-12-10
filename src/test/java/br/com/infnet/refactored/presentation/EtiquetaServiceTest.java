package br.com.infnet.presentation;

import br.com.infnet.refactored.domain.Entrega;
import br.com.infnet.refactored.presentation.EtiquetaService;
import br.com.infnet.refactored.service.frete.FretePadrao;
import br.com.infnet.refactored.service.promocao.PromocaoService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EtiquetaServiceTest {
    private final EtiquetaService etiquetaService = new EtiquetaService(new PromocaoService());

    private final Entrega entregaSample = new Entrega(
            "Rua dos bobos",
            5.5,
            new FretePadrao(),
            "Fulano D'Tal"
    );

    @Test
    void deveGerarEtiqueta() {
        String resultado = etiquetaService.gerarEtiqueta(entregaSample);

        assertEquals("""
        Destinatário: Fulano D'Tal
        Endereço: Rua dos bobos
        Valor do Frete: R$6,60
        """,
                resultado);
    }

    @Test
    void deveGerarResumoPedido() {
        String resultado = etiquetaService.gerarResumoPedido(entregaSample);

        assertEquals("Pedido para Fulano D'Tal com frete tipo Frete Padrão no valor de R$6,60",
                resultado);
    }
}
