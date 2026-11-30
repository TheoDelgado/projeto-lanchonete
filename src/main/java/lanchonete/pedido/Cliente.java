package lanchonete.pedido;

import java.util.Observable;
import java.util.Observer;

/**
 * OBSERVER: o cliente é avisado automaticamente sempre que o estado
 * do seu pedido muda, sem precisar ficar perguntando.
 */
public class Cliente implements Observer {

    private String nome;
    private String endereco;
    private String ultimaNotificacao;

    public Cliente(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getUltimaNotificacao() {
        return ultimaNotificacao;
    }

    public void update(Observable observable, Object arg) {
        Pedido pedido = (Pedido) observable;
        this.ultimaNotificacao = "Olá, " + this.nome + "! Seu pedido " + pedido.getNumero()
                + " agora está: " + pedido.getNomeEstado();
    }
}
