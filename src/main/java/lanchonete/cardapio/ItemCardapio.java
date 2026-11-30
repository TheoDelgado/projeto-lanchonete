package lanchonete.cardapio;

/**
 * Componente comum do COMPOSITE e do DECORATOR.
 * Produto, Combo e qualquer item com adicional são tratados da mesma forma.
 */
public interface ItemCardapio {

    String getDescricao();

    float getPreco();
}
