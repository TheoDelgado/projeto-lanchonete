package lanchonete.cardapio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemCardapioTest {

    // ----- Produto (folha do Composite) -----

    @Test
    void deveRetornarDescricaoEPrecoDoProduto() {
        ItemCardapio xBurger = new Produto("X-Burger", 20.0f);

        assertEquals("X-Burger", xBurger.getDescricao());
        assertEquals(20.0f, xBurger.getPreco(), 0.01f);
    }

    // ----- Decorator -----

    @Test
    void deveAcrescentarBaconAoProduto() {
        ItemCardapio item = new Bacon(new Produto("X-Burger", 20.0f));

        assertEquals("X-Burger + Bacon", item.getDescricao());
        assertEquals(24.0f, item.getPreco(), 0.01f);
    }

    @Test
    void deveAcrescentarQueijoExtraAoProduto() {
        ItemCardapio item = new QueijoExtra(new Produto("X-Burger", 20.0f));

        assertEquals("X-Burger + Queijo extra", item.getDescricao());
        assertEquals(23.0f, item.getPreco(), 0.01f);
    }

    @Test
    void deveEmpilharAdicionais() {
        ItemCardapio item = new QueijoExtra(new Bacon(new Produto("X-Burger", 20.0f)));

        assertEquals("X-Burger + Bacon + Queijo extra", item.getDescricao());
        assertEquals(27.0f, item.getPreco(), 0.01f);
    }

    // ----- Combo (composto do Composite) -----

    @Test
    void deveCalcularPrecoDoComboComDesconto() {
        Combo combo = new Combo("Combo Clássico", 10.0f);
        combo.adicionar(new Produto("X-Burger", 20.0f));
        combo.adicionar(new Produto("Batata", 8.0f));
        combo.adicionar(new Produto("Refrigerante", 6.0f));

        assertEquals("Combo Clássico (X-Burger, Batata, Refrigerante)", combo.getDescricao());
        assertEquals(30.6f, combo.getPreco(), 0.01f);
    }

    @Test
    void deveAceitarItemComAdicionalDentroDoCombo() {
        Combo combo = new Combo("Combo Simples", 0.0f);
        combo.adicionar(new Bacon(new Produto("X-Burger", 20.0f)));
        combo.adicionar(new Produto("Refrigerante", 6.0f));

        assertEquals("Combo Simples (X-Burger + Bacon, Refrigerante)", combo.getDescricao());
        assertEquals(30.0f, combo.getPreco(), 0.01f);
    }

    @Test
    void deveAceitarComboDentroDeCombo() {
        Combo duplo = new Combo("Combo Duplo", 10.0f);
        duplo.adicionar(new Produto("X-Burger", 20.0f));
        duplo.adicionar(new Produto("Batata", 8.0f));

        Combo festa = new Combo("Festa", 0.0f);
        festa.adicionar(duplo);
        festa.adicionar(new Produto("Refrigerante", 6.0f));

        assertEquals("Festa (Combo Duplo (X-Burger, Batata), Refrigerante)", festa.getDescricao());
        assertEquals(31.2f, festa.getPreco(), 0.01f);
    }

    @Test
    void deveCalcularComboVazioComoZero() {
        Combo combo = new Combo("Vazio", 10.0f);

        assertEquals(0.0f, combo.getPreco(), 0.01f);
    }
}
