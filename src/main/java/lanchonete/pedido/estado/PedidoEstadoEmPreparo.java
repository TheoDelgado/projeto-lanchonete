package lanchonete.pedido.estado;

import lanchonete.pedido.Pedido;

/**
 * Em preparo: só pode ser entregue. Depois que a cozinha começou, não dá mais para cancelar.
 */
public class PedidoEstadoEmPreparo extends PedidoEstado {

    private PedidoEstadoEmPreparo() {};
    private static PedidoEstadoEmPreparo instance = new PedidoEstadoEmPreparo();
    public static PedidoEstadoEmPreparo getInstance() {
        return instance;
    }

    public String getNome() {
        return "Em preparo";
    }

    public boolean entregar(Pedido pedido) {
        pedido.setEstado(PedidoEstadoEntregue.getInstance());
        return true;
    }
}
