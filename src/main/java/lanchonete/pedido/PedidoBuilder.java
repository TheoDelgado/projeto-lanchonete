package lanchonete.pedido;

import lanchonete.cardapio.ItemCardapio;
import lanchonete.config.Configuracao;
import lanchonete.pagamento.EstrategiaPagamento;

/**
 * BUILDER: monta o pedido passo a passo e concentra todas as validações
 * no build(). Só o que é obrigatório precisa ser informado; a observação
 * é opcional. Nunca existe um pedido incompleto em circulação.
 */
public class PedidoBuilder {

    private Pedido pedido;

    public PedidoBuilder() {
        pedido = new Pedido();
    }

    public PedidoBuilder setNumero(int numero) {
        pedido.setNumero(numero);
        return this;
    }

    public PedidoBuilder setCliente(Cliente cliente) {
        pedido.setCliente(cliente);
        return this;
    }

    public PedidoBuilder setObservacao(String observacao) {
        pedido.setObservacao(observacao);
        return this;
    }

    public PedidoBuilder addItem(ItemCardapio item) {
        pedido.addItem(item);
        return this;
    }

    public PedidoBuilder setPagamento(EstrategiaPagamento pagamento) {
        pedido.setPagamento(pagamento);
        return this;
    }

    public Pedido build() {
        if (pedido.getNumero() <= 0) {
            throw new IllegalArgumentException("Número inválido");
        }
        Cliente cliente = pedido.getCliente();
        if (cliente == null || vazio(cliente.getNome())) {
            throw new IllegalArgumentException("Cliente inválido");
        }
        if (vazio(cliente.getEndereco())) {
            throw new IllegalArgumentException("Endereço inválido");
        }
        if (pedido.getItens().isEmpty()) {
            throw new IllegalArgumentException("Pedido sem itens");
        }
        if (pedido.getPagamento() == null) {
            throw new IllegalArgumentException("Forma de pagamento não informada");
        }
        if (pedido.calcularSubtotal() < Configuracao.getInstance().getValorMinimoPedido()) {
            throw new IllegalArgumentException("Valor mínimo do pedido não atingido");
        }
        return pedido;
    }

    private boolean vazio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}
