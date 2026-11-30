package lanchonete.cardapio;

/**
 * DECORATOR: acrescenta um adicional (preço e descrição) a qualquer item
 * do cardápio, sem criar uma subclasse para cada combinação possível.
 * Os adicionais podem ser empilhados.
 */
public abstract class AdicionalDecorator implements ItemCardapio {

    private ItemCardapio item;

    public AdicionalDecorator(ItemCardapio item) {
        this.item = item;
    }

    public abstract float getPrecoAdicional();

    public abstract String getNomeAdicional();

    public float getPreco() {
        return this.item.getPreco() + this.getPrecoAdicional();
    }

    public String getDescricao() {
        return this.item.getDescricao() + " + " + this.getNomeAdicional();
    }
}
