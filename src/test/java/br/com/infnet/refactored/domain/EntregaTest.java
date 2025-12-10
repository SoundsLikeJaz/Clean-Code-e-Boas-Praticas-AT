package br.com.infnet.domain;

import br.com.infnet.refactored.domain.Entrega;
import br.com.infnet.refactored.service.frete.FretePadrao;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EntregaTest {
    @Test
    public void deveCriarEntrega() {
        Entrega entrega = new Entrega(
                "Rua dos bobos",
                5.5,
                new FretePadrao(),
                "Fulano D'Tal"
        );

        assertEquals("Rua dos bobos", entrega.getEndereco());
        assertEquals(5.5, entrega.getPeso());
        assertEquals("Frete Padrão", entrega.getTipoFrete().getNome());
        assertEquals("Fulano D'Tal", entrega.getDestinatario());
    }

    @Test
    public void enderecoVazioDeveLancarExcecao() {
        assertThrows(IllegalArgumentException.class, () ->
                new Entrega("",
                        5.5,
                        new FretePadrao(),
                        "Fulano D'Tal"));
    }

    @Test
    public void enderecoNuloDeveLancarExcecao() {
        assertThrows(IllegalArgumentException.class, () ->
                new Entrega(null,
                        5.5,
                        new FretePadrao(),
                        "Fulano D'Tal"));
    }

    @Test
    public void pesoZeroDeveLancarExcecao() {
        assertThrows(IllegalArgumentException.class, () ->
                new Entrega("Rua dos bobos",
                        0,
                        new FretePadrao(),
                        "Fulano D'Tal"));
    }

    @Test
    public void pesoNegativoDeveLancarExcecao() {
        assertThrows(IllegalArgumentException.class, () ->
                new Entrega("Rua dos bobos",
                        -1,
                        new FretePadrao(),
                        "Fulano D'Tal"));
    }

    @Test
    public void destinatarioNuloDeveLancarExcecao() {
        assertThrows(IllegalArgumentException.class, () ->
                new Entrega("Rua dos bobos",
                        5.5,
                        new FretePadrao(),
                        null));
    }

    @Test
    public void destinatarioVazioDeveLancarExcecao() {
        assertThrows(IllegalArgumentException.class, () ->
                new Entrega("Rua dos bobos",
                        5.5,
                        new FretePadrao(),
                        ""));
    }

    @Test
    public void destinatarioNomeMuitoCurtoDeveLancarExcecao() {
        assertThrows(IllegalArgumentException.class, () ->
                new Entrega("Rua dos bobos",
                        5.5,
                        new FretePadrao(),
                        "F D"));
    }

    @Test
    public void destinatarioSemSobrenomeDeveLancarExcecao() {
        assertThrows(IllegalArgumentException.class, () ->
                new Entrega("Rua dos bobos",
                        5.5,
                        new FretePadrao(),
                        "Fulano"));
    }
}
