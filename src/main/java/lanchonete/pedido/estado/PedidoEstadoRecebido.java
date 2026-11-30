package lanchonete.pedido.estado;

import lanchonete.pedido.Pedido;

/**
 * Pedido recém-feito: pode começar a ser preparado ou ser cancelado.
 * Os estados não guardam dados do pedido, então cada um é um Singleton compartilhado.
 */
public class PedidoEstadoRecebido extends PedidoEstado {

    private PedidoEstadoRecebido() {};
    private static PedidoEstadoRecebido instance = new PedidoEstadoRecebido();
    public static PedidoEstadoRecebido getInstance() {
        return instance;
    }

    public String getNome() {
        return "Recebido";
    }

    public boolean preparar(Pedido pedido) {
        pedido.setEstado(PedidoEstadoEmPreparo.getInstance());
        return true;
    }

    public boolean cancelar(Pedido pedido) {
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
        return true;
    }
}
