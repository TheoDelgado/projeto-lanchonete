package lanchonete.pedido;

import lanchonete.cardapio.ItemCardapio;
import lanchonete.cardapio.Produto;
import lanchonete.config.Configuracao;
import lanchonete.pagamento.EstrategiaPagamento;
import lanchonete.pagamento.PagamentoPix;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoBuilderTest {

    Cliente ana;
    ItemCardapio xBurger;
    EstrategiaPagamento pix;

    @BeforeEach
    void setUp() {
        Configuracao.getInstance().restaurarPadrao();
        ana = new Cliente("Ana", "Rua das Flores, 10");
        xBurger = new Produto("X-Burger", 20.0f);
        pix = new PagamentoPix();
    }

    @AfterEach
    void tearDown() {
        Configuracao.getInstance().restaurarPadrao();
    }

    @Test
    void deveConstruirPedidoValidoApenasComCamposObrigatorios() {
        Pedido pedido = new PedidoBuilder()
                .setNumero(1)
                .setCliente(ana)
                .addItem(xBurger)
                .setPagamento(pix)
                .build();

        assertEquals(1, pedido.getNumero());
        assertSame(ana, pedido.getCliente());
        assertEquals(1, pedido.getItens().size());
        assertEquals("", pedido.getObservacao());
        assertEquals("Recebido", pedido.getNomeEstado());
    }

    @Test
    void deveGuardarObservacaoOpcional() {
        Pedido pedido = new PedidoBuilder()
                .setNumero(1)
                .setCliente(ana)
                .setObservacao("Sem cebola")
                .addItem(xBurger)
                .setPagamento(pix)
                .build();

        assertEquals("Sem cebola", pedido.getObservacao());
    }

    @Test
    void deveRetornarExcecaoParaPedidoSemNumero() {
        PedidoBuilder builder = new PedidoBuilder()
                .setCliente(ana)
                .addItem(xBurger)
                .setPagamento(pix);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, builder::build);
        assertEquals("Número inválido", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaPedidoSemCliente() {
        PedidoBuilder builder = new PedidoBuilder()
                .setNumero(1)
                .addItem(xBurger)
                .setPagamento(pix);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, builder::build);
        assertEquals("Cliente inválido", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaClienteSemNome() {
        PedidoBuilder builder = new PedidoBuilder()
                .setNumero(1)
                .setCliente(new Cliente("  ", "Rua das Flores, 10"))
                .addItem(xBurger)
                .setPagamento(pix);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, builder::build);
        assertEquals("Cliente inválido", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaClienteSemEndereco() {
        PedidoBuilder builder = new PedidoBuilder()
                .setNumero(1)
                .setCliente(new Cliente("Ana", ""))
                .addItem(xBurger)
                .setPagamento(pix);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, builder::build);
        assertEquals("Endereço inválido", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaPedidoSemItens() {
        PedidoBuilder builder = new PedidoBuilder()
                .setNumero(1)
                .setCliente(ana)
                .setPagamento(pix);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, builder::build);
        assertEquals("Pedido sem itens", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaPedidoSemFormaDePagamento() {
        PedidoBuilder builder = new PedidoBuilder()
                .setNumero(1)
                .setCliente(ana)
                .addItem(xBurger);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, builder::build);
        assertEquals("Forma de pagamento não informada", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaPedidoAbaixoDoValorMinimo() {
        PedidoBuilder builder = new PedidoBuilder()
                .setNumero(1)
                .setCliente(ana)
                .addItem(new Produto("Refrigerante", 6.0f))
                .setPagamento(pix);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, builder::build);
        assertEquals("Valor mínimo do pedido não atingido", e.getMessage());
    }

    @Test
    void deveUsarValorMinimoDefinidoNaConfiguracao() {
        Configuracao.getInstance().setValorMinimoPedido(5.0f);

        Pedido pedido = new PedidoBuilder()
                .setNumero(1)
                .setCliente(ana)
                .addItem(new Produto("Refrigerante", 6.0f))
                .setPagamento(pix)
                .build();

        assertNotNull(pedido);
    }
}
