package br.com.infnet.refactored.service.promocao;

import br.com.infnet.refactored.domain.Entrega;

public class PromocaoAltoPeso implements RegraDePromocao {
    private static final int PESO_MINIMO_FRETE_PROMOCIONAL = 10;

    @Override
    public boolean aplicavel(Entrega entrega) {
        return entrega.getPeso() > PESO_MINIMO_FRETE_PROMOCIONAL;
    }

    @Override
    public double aplicar(Entrega entrega) {
        return entrega.getPeso() - 1;
    }
}
