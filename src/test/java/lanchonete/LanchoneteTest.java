package lanchonete;

import lanchonete.cardapio.Bacon;
import lanchonete.cardapio.Combo;
import lanchonete.cardapio.ItemCardapio;
import lanchonete.cardapio.Produto;
import lanchonete.config.Configuracao;
import lanchonete.pagamento.PagamentoPix;
import lanchonete.pedido.Cliente;
import lanchonete.pedido.Pedido;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LanchoneteTest {

    Lanchonete lanchonete;
    Cliente ana;
    ItemCardapio xBurgerComBacon;
    ItemCardapio batata;

    @BeforeEach
    void setUp() {
        Configuracao.getInstance().restaurarPadrao();
        lanchonete = new Lanchonete();
        ana = new Cliente("Ana", "Rua das Flores, 10");
        xBurgerComBacon = new Bacon(new Produto("X-Burger", 20.0f)); // 24,00
        batata = new Produto("Batata", 8.0f);                        // 8,00
    }

    @AfterEach
    void tearDown() {
        Configuracao.getInstance().restaurarPadrao();
    }

    @Test
    void deveFazerPedidoComPagamentoPix() {
        Pedido pedido = lanchonete.fazerPedido(ana, "Pix", xBurgerComBacon, batata);

        assertTrue(pedido.getPagamento() instanceof PagamentoPix);
        assertEquals(2, pedido.getItens().size());
        assertEquals(35.4f, pedido.calcularTotal(), 0.01f);
        assertEquals("Recebido", pedido.getNomeEstado());
    }

    @Test
    void deveFazerPedidoComObservacao() {
        Pedido pedido = lanchonete.fazerPedido(ana, "Dinheiro", "Sem cebola", xBurgerComBacon, batata);

        assertEquals("Sem cebola", pedido.getObservacao());
        assertEquals(37.0f, pedido.calcularTotal(), 0.01f);
    }

    @Test
    void deveAceitarComboNoPedido() {
        Combo combo = new Combo("Combo Clássico", 10.0f);
        combo.adicionar(new Produto("X-Burger", 20.0f));
        combo.adicionar(new Produto("Batata", 8.0f));
        combo.adicionar(new Produto("Refrigerante", 6.0f));

        Pedido pedido = lanchonete.fazerPedido(ana, "Dinheiro", combo);

        // combo: 34,00 - 10% = 30,60 + entrega 5,00
        assertEquals(35.6f, pedido.calcularTotal(), 0.01f);
    }

    @Test
    void deveNumerarPedidosEmSequencia() {
        Pedido primeiro = lanchonete.fazerPedido(ana, "Pix", xBurgerComBacon);
        Pedido segundo = lanchonete.fazerPedido(ana, "Pix", batata, xBurgerComBacon);

        assertEquals(1, primeiro.getNumero());
        assertEquals(2, segundo.getNumero());
    }

    @Test
    void deveNotificarClienteECozinhaAutomaticamente() {
        Pedido pedido = lanchonete.fazerPedido(ana, "Pix", xBurgerComBacon, batata);

        pedido.preparar();

        assertEquals("Olá, Ana! Seu pedido 1 agora está: Em preparo", ana.getUltimaNotificacao());
        assertEquals("Cozinha: pedido 1 agora está Em preparo", lanchonete.getCozinha().getUltimaNotificacao());
    }

    @Test
    void deveRetornarExcecaoParaFormaDePagamentoInexistente() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> lanchonete.fazerPedido(ana, "Boleto", xBurgerComBacon, batata));

        assertEquals("Forma de pagamento inexistente", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaPedidoAbaixoDoValorMinimo() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> lanchonete.fazerPedido(ana, "Pix", new Produto("Refrigerante", 6.0f)));

        assertEquals("Valor mínimo do pedido não atingido", e.getMessage());
    }

    @Test
    void naoDeveConsumirNumeroQuandoOPedidoForRecusado() {
        assertThrows(IllegalArgumentException.class,
                () -> lanchonete.fazerPedido(ana, "Boleto", xBurgerComBacon));

        Pedido pedido = lanchonete.fazerPedido(ana, "Pix", xBurgerComBacon);

        assertEquals(1, pedido.getNumero());
    }

    @Test
    void deveGerarResumoDoPedido() {
        Pedido pedido = lanchonete.fazerPedido(ana, "Pix", xBurgerComBacon, batata);

        assertEquals("Pedido 1 | Cliente: Ana | Itens: X-Burger + Bacon; Batata | Total: R$ 35.40 | Estado: Recebido",
                lanchonete.gerarResumo(pedido));
    }
}
