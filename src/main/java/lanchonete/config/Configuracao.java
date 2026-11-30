package lanchonete.config;

/**
 * SINGLETON: configurações globais da lanchonete.
 * Só existe uma configuração, compartilhada por todo o sistema
 * (o pedido usa a taxa de entrega e o builder usa o valor mínimo).
 */
public class Configuracao {

    private Configuracao() {
        restaurarPadrao();
    }

    private static Configuracao instance = new Configuracao();

    public static Configuracao getInstance() {
        return instance;
    }

    private float taxaEntrega;
    private float valorMinimoPedido;

    public void restaurarPadrao() {
        this.taxaEntrega = 5.0f;
        this.valorMinimoPedido = 15.0f;
    }

    public float getTaxaEntrega() {
        return taxaEntrega;
    }

    public void setTaxaEntrega(float taxaEntrega) {
        this.taxaEntrega = taxaEntrega;
    }

    public float getValorMinimoPedido() {
        return valorMinimoPedido;
    }

    public void setValorMinimoPedido(float valorMinimoPedido) {
        this.valorMinimoPedido = valorMinimoPedido;
    }
}
