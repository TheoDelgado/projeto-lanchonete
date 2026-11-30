package lanchonete.pedido;

import lanchonete.cardapio.Bacon;
import lanchonete.cardapio.Produto;
import lanchonete.config.Configuracao;
import lanchonete.pagamento.EstrategiaPagamento;
import lanchonete.pagamento.PagamentoCartao;
import lanchonete.pagamento.PagamentoDinheiro;
import lanchonete.pagamento.PagamentoPix;
import lanchonete.pedido.estado.PedidoEstadoCancelado;
import lanchonete.pedido.estado.PedidoEstadoEmPreparo;
import lanchonete.pedido.estado.PedidoEstadoEntregue;
import lanchonete.pedido.estado.PedidoEstadoRecebido;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @BeforeEach
    void setUp() {
        Configuracao.getInstance().restaurarPadrao();
    }

    @AfterEach
    void tearDown() {
        Configuracao.getInstance().restaurarPadrao();
    }

    // Pedido de R$ 32,00: X-Burger com bacon (24,00) + batata (8,00)
    private Pedido criarPedido(EstrategiaPagamento pagamento) {
        return new PedidoBuilder()
                .setNumero(1)
                .setCliente(new Cliente("Ana", "Rua das Flores, 10"))
                .addItem(new Bacon(new Produto("X-Burger", 20.0f)))
                .addItem(new Produto("Batata", 8.0f))
                .setPagamento(pagamento)
                .build();
    }

    // ----- Valores (Strategy + Singleton) -----

    @Test
    void deveCalcularSubtotal() {
        assertEquals(32.0f, criarPedido(new PagamentoPix()).calcularSubtotal(), 0.01f);
    }

    @Test
    void deveCalcularTotalComPix() {
        // 32,00 - 5% = 30,40 + entrega 5,00
        assertEquals(35.4f, criarPedido(new PagamentoPix()).calcularTotal(), 0.01f);
    }

    @Test
    void deveCalcularTotalComCartao() {
        // 32,00 + 3% = 32,96 + entrega 5,00
        assertEquals(37.96f, criarPedido(new PagamentoCartao()).calcularTotal(), 0.01f);
    }

    @Test
    void deveCalcularTotalEmDinheiro() {
        // 32,00 + entrega 5,00
        assertEquals(37.0f, criarPedido(new PagamentoDinheiro()).calcularTotal(), 0.01f);
    }

    @Test
    void deveUsarTaxaDeEntregaDaConfiguracao() {
        Pedido pedido = criarPedido(new PagamentoDinheiro());
        Configuracao.getInstance().setTaxaEntrega(10.0f);

        assertEquals(42.0f, pedido.calcularTotal(), 0.01f);
    }

    // ----- Pedido recebido -----

    @Test
    void deveIniciarComoRecebido() {
        Pedido pedido = criarPedido(new PagamentoPix());

        assertEquals("Recebido", pedido.getNomeEstado());
        assertSame(PedidoEstadoRecebido.getInstance(), pedido.getEstado());
    }

    @Test
    void devePrepararPedidoRecebido() {
        Pedido pedido = criarPedido(new PagamentoPix());

        assertTrue(pedido.preparar());
        assertSame(PedidoEstadoEmPreparo.getInstance(), pedido.getEstado());
        assertEquals("Em preparo", pedido.getNomeEstado());
    }

    @Test
    void naoDeveEntregarPedidoRecebido() {
        Pedido pedido = criarPedido(new PagamentoPix());

        assertFalse(pedido.entregar());
        assertEquals("Recebido", pedido.getNomeEstado());
    }

    @Test
    void deveCancelarPedidoRecebido() {
        Pedido pedido = criarPedido(new PagamentoPix());

        assertTrue(pedido.cancelar());
        assertSame(PedidoEstadoCancelado.getInstance(), pedido.getEstado());
    }

    // ----- Pedido em preparo -----

    @Test
    void naoDevePrepararPedidoEmPreparo() {
        Pedido pedido = criarPedido(new PagamentoPix());
        pedido.preparar();

        assertFalse(pedido.preparar());
    }

    @Test
    void deveEntregarPedidoEmPreparo() {
        Pedido pedido = criarPedido(new PagamentoPix());
        pedido.preparar();

        assertTrue(pedido.entregar());
        assertSame(PedidoEstadoEntregue.getInstance(), pedido.getEstado());
    }

    @Test
    void naoDeveCancelarPedidoEmPreparo() {
        Pedido pedido = criarPedido(new PagamentoPix());
        pedido.preparar();

        assertFalse(pedido.cancelar());
        assertEquals("Em preparo", pedido.getNomeEstado());
    }

    // ----- Estados finais -----

    @Test
    void naoDeveAlterarPedidoEntregue() {
        Pedido pedido = criarPedido(new PagamentoPix());
        pedido.preparar();
        pedido.entregar();

        assertFalse(pedido.preparar());
        assertFalse(pedido.entregar());
        assertFalse(pedido.cancelar());
        assertEquals("Entregue", pedido.getNomeEstado());
    }

    @Test
    void naoDeveAlterarPedidoCancelado() {
        Pedido pedido = criarPedido(new PagamentoPix());
        pedido.cancelar();

        assertFalse(pedido.preparar());
        assertFalse(pedido.entregar());
        assertFalse(pedido.cancelar());
        assertEquals("Cancelado", pedido.getNomeEstado());
    }
}
