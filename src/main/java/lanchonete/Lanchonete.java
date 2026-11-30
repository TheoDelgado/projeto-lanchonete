package lanchonete;

import lanchonete.cardapio.ItemCardapio;
import lanchonete.pagamento.EstrategiaPagamento;
import lanchonete.pagamento.PagamentoFactory;
import lanchonete.pedido.Cliente;
import lanchonete.pedido.Cozinha;
import lanchonete.pedido.Pedido;
import lanchonete.pedido.PedidoBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * FACADE: ponto de entrada único do sistema. Quem usa a lanchonete faz o
 * pedido em uma chamada e não precisa saber que, por trás, a Factory escolhe
 * o pagamento, o Builder monta e valida o pedido e o Observer inscreve
 * cliente e cozinha.
 */
public class Lanchonete {

    private int proximoNumero = 1;
    private Cozinha cozinha = new Cozinha();

    public Cozinha getCozinha() {
        return cozinha;
    }

    public Pedido fazerPedido(Cliente cliente, String formaPagamento, ItemCardapio... itens) {
        return fazerPedido(cliente, formaPagamento, "", itens);
    }

    public Pedido fazerPedido(Cliente cliente, String formaPagamento, String observacao, ItemCardapio... itens) {
        EstrategiaPagamento pagamento = PagamentoFactory.obterPagamento(formaPagamento);

        PedidoBuilder builder = new PedidoBuilder()
                .setNumero(proximoNumero)
                .setCliente(cliente)
                .setObservacao(observacao)
                .setPagamento(pagamento);
        for (ItemCardapio item : itens) {
            builder.addItem(item);
        }
        Pedido pedido = builder.build();

        pedido.addObserver(cliente);
        pedido.addObserver(cozinha);
        proximoNumero++;
        return pedido;
    }

    public String gerarResumo(Pedido pedido) {
        List<String> descricoes = new ArrayList<String>();
        for (ItemCardapio item : pedido.getItens()) {
            descricoes.add(item.getDescricao());
        }
        return "Pedido " + pedido.getNumero()
                + " | Cliente: " + pedido.getCliente().getNome()
                + " | Itens: " + String.join("; ", descricoes)
                + " | Total: R$ " + String.format(Locale.US, "%.2f", pedido.calcularTotal())
                + " | Estado: " + pedido.getNomeEstado();
    }
}
