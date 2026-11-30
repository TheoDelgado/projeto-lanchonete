package lanchonete.pagamento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstrategiaPagamentoTest {

    @Test
    void devePagarComPixComDesconto() {
        EstrategiaPagamento pagamento = new PagamentoPix();

        assertEquals(95.0f, pagamento.calcular(100.0f), 0.01f);
    }

    @Test
    void devePagarComCartaoComAcrescimo() {
        EstrategiaPagamento pagamento = new PagamentoCartao();

        assertEquals(103.0f, pagamento.calcular(100.0f), 0.01f);
    }

    @Test
    void devePagarEmDinheiroSemAlteracao() {
        EstrategiaPagamento pagamento = new PagamentoDinheiro();

        assertEquals(100.0f, pagamento.calcular(100.0f), 0.01f);
    }
}
