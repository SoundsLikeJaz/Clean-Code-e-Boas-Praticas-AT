package br.com.infnet.refactored.service.promocao;

import br.com.infnet.refactored.domain.Entrega;

public interface RegraDePromocao {
    double aplicar(Entrega entrega);
    boolean aplicavel(Entrega entrega);
}
