package lanchonete.pedido;

import lanchonete.cardapio.Produto;
import lanchonete.config.Configuracao;
import lanchonete.pagamento.PagamentoPix;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificacaoTest {

    Pedido pedido;
    Cliente cliente;
    Cozinha cozinha;

    @BeforeEach
    void setUp() {
        Configuracao.getInstance().restaurarPadrao();
        cliente = new Cliente("Ana", "Rua das Flores, 10");
        cozinha = new Cozinha();
        pedido = new PedidoBuilder()
                .setNumero(1)
                .setCliente(cliente)
                .addItem(new Produto("X-Burger", 20.0f))
                .setPagamento(new PagamentoPix())
                .build();
    }

    @Test
    void deveNotificarClienteQuandoPedidoForPreparado() {
        pedido.addObserver(cliente);

        pedido.preparar();

        assertEquals("Olá, Ana! Seu pedido 1 agora está: Em preparo", cliente.getUltimaNotificacao());
    }

    @Test
    void deveNotificarCozinhaQuandoPedidoForCancelado() {
        pedido.addObserver(cozinha);

        pedido.cancelar();

        assertEquals("Cozinha: pedido 1 agora está Cancelado", cozinha.getUltimaNotificacao());
    }

    @Test
    void deveNotificarClienteECozinhaAoMesmoTempo() {
        pedido.addObserver(cliente);
        pedido.addObserver(cozinha);

        pedido.preparar();
        pedido.entregar();

        assertEquals("Olá, Ana! Seu pedido 1 agora está: Entregue", cliente.getUltimaNotificacao());
        assertEquals("Cozinha: pedido 1 agora está Entregue", cozinha.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarQuandoATransicaoForInvalida() {
        pedido.addObserver(cliente);

        boolean entregou = pedido.entregar(); // pedido ainda está "Recebido"

        assertFalse(entregou);
        assertNull(cliente.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarObservadorNaoInscrito() {
        pedido.addObserver(cliente);

        pedido.preparar();

        assertNull(cozinha.getUltimaNotificacao());
    }
}
