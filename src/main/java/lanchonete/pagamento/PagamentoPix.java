package lanchonete.pagamento;

/**
 * Pix: 5% de desconto.
 */
public class PagamentoPix implements EstrategiaPagamento {

    public float calcular(float valor) {
        return valor * 0.95f;
    }
}
