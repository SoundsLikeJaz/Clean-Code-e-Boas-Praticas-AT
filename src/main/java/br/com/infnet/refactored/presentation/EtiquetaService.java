package br.com.infnet.refactored.presentation;

import br.com.infnet.refactored.domain.Entrega;
import br.com.infnet.refactored.service.promocao.PromocaoService;

public class EtiquetaService {
    private final PromocaoService promocaoService;

    public EtiquetaService(PromocaoService promocaoService) {
        this.promocaoService = promocaoService;
    }

    public String gerarEtiqueta(Entrega entrega) {
        double frete = promocaoService.calcularFretePromocional(entrega);

        return """
        Destinatário: %s
        Endereço: %s
        Valor do Frete: R$%.2f
        """.formatted(entrega.getDestinatario(), entrega.getEndereco(), frete);
    }

    public String gerarResumoPedido(Entrega entrega) {
        double frete = promocaoService.calcularFretePromocional(entrega);

        return "Pedido para %s com frete tipo %s no valor de R$%.2f".formatted(entrega.getDestinatario(),
                entrega.getTipoFrete().getNome(), frete);
    }
}
