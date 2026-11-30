package lanchonete.cardapio;

/**
 * COMPOSITE (folha): um produto simples do cardápio.
 */
public class Produto implements ItemCardapio {

    private String nome;
    private float preco;

    public Produto(String nome, float preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getDescricao() {
        return nome;
    }

    public float getPreco() {
        return preco;
    }
}
