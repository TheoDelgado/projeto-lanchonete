package lanchonete.pagamento;

/**
 * Cartão: 3% de acréscimo (taxa da maquininha repassada ao cliente).
 */
public class PagamentoCartao implements EstrategiaPagamento {

    public float calcular(float valor) {
        return valor * 1.03f;
    }
}
