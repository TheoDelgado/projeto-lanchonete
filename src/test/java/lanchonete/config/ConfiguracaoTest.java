package lanchonete.config;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConfiguracaoTest {

    @AfterEach
    void tearDown() {
        Configuracao.getInstance().restaurarPadrao();
    }

    @Test
    void deveRetornarSempreAMesmaInstancia() {
        assertSame(Configuracao.getInstance(), Configuracao.getInstance());
    }

    @Test
    void deveTerValoresPadrao() {
        assertEquals(5.0f, Configuracao.getInstance().getTaxaEntrega(), 0.01f);
        assertEquals(15.0f, Configuracao.getInstance().getValorMinimoPedido(), 0.01f);
    }

    @Test
    void deveCompartilharAlteracoesEmQualquerLugarDoSistema() {
        Configuracao.getInstance().setTaxaEntrega(8.0f);

        assertEquals(8.0f, Configuracao.getInstance().getTaxaEntrega(), 0.01f);
    }

    @Test
    void deveRestaurarValoresPadrao() {
        Configuracao.getInstance().setTaxaEntrega(8.0f);
        Configuracao.getInstance().setValorMinimoPedido(30.0f);

        Configuracao.getInstance().restaurarPadrao();

        assertEquals(5.0f, Configuracao.getInstance().getTaxaEntrega(), 0.01f);
        assertEquals(15.0f, Configuracao.getInstance().getValorMinimoPedido(), 0.01f);
    }
}
