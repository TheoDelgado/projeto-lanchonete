package lanchonete.cardapio;

public class Bacon extends AdicionalDecorator {

    public Bacon(ItemCardapio item) {
        super(item);
    }

    public float getPrecoAdicional() {
        return 4.0f;
    }

    public String getNomeAdicional() {
        return "Bacon";
    }
}
