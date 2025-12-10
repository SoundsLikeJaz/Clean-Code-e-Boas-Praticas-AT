package br.com.infnet.refactored.service.frete;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculadoraServiceTest {
    @ParameterizedTest
    @MethodSource("fornecerTiposDeFrete")
    void deveCalcularFreteCorretamente(
            CalculadoraFrete tipoFrete,
            double peso,
            double esperado,
            String nomeFrete
    ) {
        double resultado = tipoFrete.calcularFrete(peso);

        assertEquals(esperado, resultado, 0.1);
        assertEquals(nomeFrete, tipoFrete.getNome());
    }

    @ParameterizedTest
    @MethodSource("fornecerFreteEPesosInvalidos")
    void deveLancarExceocaoPesoInvalido(
            CalculadoraFrete tipoFrete,
            double peso
    ) {
        assertThrows(IllegalArgumentException.class,
                () -> tipoFrete.calcularFrete(peso));
    }

    static Stream<Object[]> fornecerTiposDeFrete() {
        return Stream.of(
                new Object[]{new FretePadrao(), 10.0, 12.0, "Frete Padrão"},
                new Object[]{new FretePadrao(), 12.5, 15.0, "Frete Padrão"},

                new Object[]{new FreteExpresso(), 10.0, 25.0, "Frete Expresso"},
                new Object[]{new FreteExpresso(), 12.5, 28.75, "Frete Expresso"},

                new Object[]{new FreteEconomico(), 10.0, 6.0, "Frete Econômico"},
                new Object[]{new FreteEconomico(), 12.5, 8.75, "Frete Econômico"}
        );
    }

    static Stream<Object[]> fornecerFreteEPesosInvalidos() {
        return Stream.of(
                new Object[]{new FretePadrao(), 0.0},
                new Object[]{new FretePadrao(), -1.0},
                new Object[]{new FreteExpresso(), 0.0},
                new Object[]{new FreteExpresso(), -1.0},
                new Object[]{new FreteEconomico(), 0.0},
                new Object[]{new FreteEconomico(), -1.0}
        );
    }
}
