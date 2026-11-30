package lanchonete.pagamento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PagamentoFactoryTest {

    @Test
    void deveRetornarPagamentoPix() {
        assertTrue(PagamentoFactory.obterPagamento("Pix") instanceof PagamentoPix);
    }

    @Test
    void deveRetornarPagamentoCartao() {
        assertTrue(PagamentoFactory.obterPagamento("Cartao") instanceof PagamentoCartao);
    }

    @Test
    void deveRetornarPagamentoDinheiro() {
        assertTrue(PagamentoFactory.obterPagamento("Dinheiro") instanceof PagamentoDinheiro);
    }

    @Test
    void deveRetornarExcecaoParaPagamentoInexistente() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> PagamentoFactory.obterPagamento("Boleto"));

        assertEquals("Forma de pagamento inexistente", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaFormaDePagamentoNula() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> PagamentoFactory.obterPagamento(null));

        assertEquals("Forma de pagamento inexistente", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaClasseQueNaoEUmaEstrategia() {
        // "PagamentoFactory" existe, mas não é uma EstrategiaPagamento
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> PagamentoFactory.obterPagamento("Factory"));

        assertEquals("Forma de pagamento inválida", e.getMessage());
    }
}
