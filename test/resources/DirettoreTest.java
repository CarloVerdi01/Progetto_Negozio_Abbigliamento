package resources;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static junit.framework.TestCase.assertFalse;
import static junit.framework.TestCase.assertTrue;
import static junit.framework.TestCase.assertNotNull;

public class DirettoreTest {

    private Direttore direttore;
    private Prodotto prodotto;
    private Prodotto prodotto2;
    private Cliente cliente;
    private Cliente cliente2;

    @Before
    public void setUp() {
        direttore = new Direttore("NomeDirettore", "CognomeDirettore");
        prodotto = new Abbigliamento("Abbigliamento", "Maglietta Polo",
                "M", "Ralph Lauren", 120, "Red", "Maglietta Polo classica" );
        prodotto2 = new Abbigliamento("Abbigliamento", "Maglietta Polo",
                "L", "Ralph Lauren", 120, "Red", "Maglietta Polo classica" );
        cliente = new Cliente("NomeCliente", "CognomeCliente", "NumeroCliente");
        cliente2 = new Cliente("NomeCliente", "CognomeCliente", "NumeroCliente");
    }


    @Test
    public void testCreateCampionario() {
        direttore.createCampionario();
        Campionario campionario = Campionario.getInstance();
        assertNotNull(campionario);
    }



    @Test
    public void testAggiungiProdottoAlCampionario() {
        direttore.createCampionario();
        direttore.aggiungiProdottoAlCampionario(prodotto);
        assertTrue(direttore.getCampionario().contains(prodotto));
    }

    @Test
    public void testRimuoviProdottoDaCampionario() {
        direttore.createCampionario();
        direttore.aggiungiProdottoAlCampionario(prodotto2);
        direttore.rimuoviProdottoDaCampionario(prodotto2);
        assertFalse(direttore.getCampionario().contains(prodotto2));
    }



    @Test
    public void testRegisterClient() {
        direttore.registerClient(cliente);
        assertTrue(direttore.getClientiRegistrati().contains(cliente));
    }

    @Test
    public void testRegistrazioneClientegiàPresente(){ //FIXME
        direttore.registerClient(cliente);
        direttore.registerClient(cliente2);
        assertTrue(direttore.getClientiRegistrati().contains(cliente));
        assertFalse(direttore.getClientiRegistrati().contains(cliente2));
    }

}
