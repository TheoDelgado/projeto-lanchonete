package lanchonete.pagamento;

/**
 * Dinheiro: sem desconto e sem acréscimo.
 */
public class PagamentoDinheiro implements EstrategiaPagamento {

    public float calcular(float valor) {
        return valor;
    }
}
