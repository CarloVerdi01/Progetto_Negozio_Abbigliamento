package resources;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;

public class CommessoTest {

    private Commesso commesso;
    private Negozio negozio;
    private Magazzino magazzino;

    private Magazziniere magazziniere;
    private Prodotto prodotto;
    private Carrello carrello;
    private Direttore direttore;

    @Before
    public void setUp() {
        commesso = new Commesso("NomeCommesso", "CognomeCommesso");
        negozio = new Negozio();
        magazzino = new Magazzino();
        prodotto = new Abbigliamento("Abbigliamento", "Maglietta Polo",
                "M", "Ralph Lauren", 120, "Red", "Maglietta Polo classica" );
        carrello = new Carrello();
        magazziniere = new Magazziniere("NomeMagazziniere", "CognomeMagazziniere");
        commesso.registerClerkObserver(magazziniere);
        magazziniere.registerStoreObserver(commesso);
        direttore = new Direttore("NomeDirettore", "CognomeDirettore");
        commesso.registerClientObserver(direttore);
    }

    @Test
    public void testCreaCarrello() {
        Carrello carrello1 = commesso.creaCarrello();
        assertNotNull(carrello1);
    }

    @Test
    public void testCercaInNegozio() {
        negozio.aggiungiProdotto(prodotto);
        assertTrue(commesso.cercaInNegozio(negozio, prodotto));
    }

    @Test
    public void testRimuoviDaNegozio() {
        negozio.aggiungiProdotto(prodotto);
        commesso.rimuoviDaNegozio(negozio, prodotto);
        assertFalse(negozio.findProduct(prodotto));
    }

    @Test
    public void testAggiungiAlNegozio() {
        commesso.aggiungiAlNegozio(negozio, prodotto);
        assertTrue(negozio.findProduct(prodotto));
    }
    @Test
    public void testAggiungiAlCarrelloQuandoDisponibile() {
        negozio.aggiungiProdotto(prodotto);
        commesso.addProductToCart(negozio, magazzino, carrello, prodotto);
        assertTrue(carrello.containsProduct(prodotto));
        assertFalse(negozio.findProduct(prodotto));
    }


    @Test
    public void testRimuoviDalCarrello() {
        carrello.addProduct(prodotto);
        commesso.removeProductFromCart(negozio, carrello, prodotto);
        assertFalse(carrello.containsProduct(prodotto));
        assertTrue(negozio.findProduct(prodotto));
    }

    @Test
    public void testRichiestaProdottoAlMagazziniere(){
        magazzino.addProduct(prodotto);
        assertTrue(magazzino.containsProduct(prodotto));
        assertFalse(negozio.findProduct(prodotto));
        commesso.addProductToCart(negozio, magazzino, carrello, prodotto);
        assertTrue(carrello.containsProduct(prodotto));
        assertFalse(magazzino.containsProduct(prodotto));
    }

    @Test
    public void testPagamentoCarrelloENotificaDirettoreNuovoCliente(){
        carrello.addProduct(prodotto);
        commesso.payCart(carrello, "Marco", "Rossi", "337594722");
        Cliente c = new Cliente("Marco", "Rossi", "337594722");
        assertTrue(direttore.isClient(c));
        assertFalse(carrello.containsProduct(prodotto));

    }



}