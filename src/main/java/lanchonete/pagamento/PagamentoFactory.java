package lanchonete.pagamento;

/**
 * FACTORY METHOD: transforma o texto digitado pelo cliente ("Pix", "Cartao",
 * "Dinheiro") na estratégia de pagamento correspondente, por reflexão.
 * Para aceitar uma nova forma de pagamento basta criar a classe
 * "Pagamento<Nome>"; esta fábrica não precisa ser alterada.
 */
public class PagamentoFactory {

    public static EstrategiaPagamento obterPagamento(String formaPagamento) {
        Object objeto = null;
        try {
            Class<?> classe = Class.forName("lanchonete.pagamento.Pagamento" + formaPagamento);
            objeto = classe.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Forma de pagamento inexistente");
        }
        if (!(objeto instanceof EstrategiaPagamento)) {
            throw new IllegalArgumentException("Forma de pagamento inválida");
        }
        return (EstrategiaPagamento) objeto;
    }
}
