package lanchonete.cardapio;

import java.util.ArrayList;
import java.util.List;

/**
 * COMPOSITE (composto): um combo agrupa itens do cardápio, que podem ser
 * produtos, itens com adicionais ou outros combos. Quem usa o combo não
 * precisa saber o que existe dentro dele.
 */
public class Combo implements ItemCardapio {

    private String nome;
    private float percentualDesconto;
    private List<ItemCardapio> itens = new ArrayList<ItemCardapio>();

    public Combo(String nome, float percentualDesconto) {
        this.nome = nome;
        this.percentualDesconto = percentualDesconto;
    }

    public void adicionar(ItemCardapio item) {
        this.itens.add(item);
    }

    public String getDescricao() {
        List<String> descricoes = new ArrayList<String>();
        for (ItemCardapio item : itens) {
            descricoes.add(item.getDescricao());
        }
        return nome + " (" + String.join(", ", descricoes) + ")";
    }

    public float getPreco() {
        float soma = 0;
        for (ItemCardapio item : itens) {
            soma += item.getPreco();
        }
        return soma * (1 - percentualDesconto / 100);
    }
}
