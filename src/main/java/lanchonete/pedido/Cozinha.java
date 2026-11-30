package lanchonete.pedido;

import java.util.Observable;
import java.util.Observer;

/**
 * OBSERVER: a cozinha também acompanha o pedido (por exemplo, para
 * interromper o preparo se ele for cancelado). Cliente e cozinha observam
 * o mesmo pedido sem que o pedido conheça nenhum dos dois.
 */
public class Cozinha implements Observer {

    private String ultimaNotificacao;

    public String getUltimaNotificacao() {
        return ultimaNotificacao;
    }

    public void update(Observable observable, Object arg) {
        Pedido pedido = (Pedido) observable;
        this.ultimaNotificacao = "Cozinha: pedido " + pedido.getNumero() + " agora está " + pedido.getNomeEstado();
    }
}
