package lanchonete.pagamento;

/**
 * STRATEGY: cada forma de pagamento calcula o valor final de um jeito.
 * O pedido só conhece esta interface.
 */
public interface EstrategiaPagamento {

    float calcular(float valor);
}
