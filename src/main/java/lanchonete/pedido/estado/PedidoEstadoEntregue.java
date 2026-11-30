package lanchonete.pedido.estado;

/**
 * Estado final: nenhuma transição é permitida.
 */
public class PedidoEstadoEntregue extends PedidoEstado {

    private PedidoEstadoEntregue() {};
    private static PedidoEstadoEntregue instance = new PedidoEstadoEntregue();
    public static PedidoEstadoEntregue getInstance() {
        return instance;
    }

    public String getNome() {
        return "Entregue";
    }
}
