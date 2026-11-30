package lanchonete.pedido.estado;

import lanchonete.pedido.Pedido;

/**
 * STATE: por padrão nenhuma transição é permitida. Cada estado concreto
 * sobrescreve apenas as transições que são válidas para ele.
 */
public abstract class PedidoEstado {

    public abstract String getNome();

    public boolean preparar(Pedido pedido) {
        return false;
    }

    public boolean entregar(Pedido pedido) {
        return false;
    }

    public boolean cancelar(Pedido pedido) {
        return false;
    }
}
