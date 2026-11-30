package lanchonete.cardapio;

public class QueijoExtra extends AdicionalDecorator {

    public QueijoExtra(ItemCardapio item) {
        super(item);
    }

    public float getPrecoAdicional() {
        return 3.0f;
    }

    public String getNomeAdicional() {
        return "Queijo extra";
    }
}
