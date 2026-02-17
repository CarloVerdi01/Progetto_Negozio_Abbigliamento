package resources;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;

public class MagazziniereTest {

    private Magazziniere magazziniere;
    private Magazzino magazzino;
    private Prodotto prodotto;
    private Prodotto prodotto2;
    private Carrello carrello;
    private Negozio negozio;

    private Commesso commesso;

    @Before
    public void setUp() {
        magazziniere = new Magazziniere("NomeMagazziniere", "CognomeMagazziniere");
        magazzino = new Magazzino();
        prodotto = new Abbigliamento("Abbigliamento", "Maglietta Polo",
                "M", "Ralph Lauren", 120, "Red", "Maglietta Polo classica");
        prodotto2 = new Abbigliamento("Abbigliamento", "Maglietta Polo",
                "L", "Ralph Lauren", 120, "Red", "Maglietta Polo classica");
        carrello = new Carrello();
        negozio = new Negozio();
        commesso = new Commesso("NomeCommesso", "CognomeCommesso");
        magazziniere.registerStoreObserver(commesso);
    }

    @Test
    public void testPassaAlNegozio() {
        ArrayList<Prodotto> prodotti = new ArrayList<>();
        prodotti.add(prodotto);
        prodotti.add(prodotto2);
        magazzino.inserisciProdottiDaCampionario(prodotti);
        ArrayList<Prodotto> prodottiPassati = magazziniere.passaAlNegozio(magazzino);
        commesso.AllestisciNegozio(negozio, magazziniere.passaAlNegozio(magazzino));
        assertFalse(magazzino.containsProducts(prodottiPassati));
        assertTrue(negozio.contains(prodottiPassati));
    }

    @Test
    public void testPassaAlCommesso() {
        magazzino.addProduct(prodotto);
        Prodotto prodottoPassato = magazziniere.passaAlCommesso(magazzino, prodotto);
        commesso.aggiungiAlNegozio(negozio, magazziniere.passaAlCommesso(magazzino, prodotto));
        assertFalse(magazzino.containsProduct(prodotto));
        assertTrue(negozio.contain(prodottoPassato));
    }

    @Test
    public void testFindProduct() {
        magazzino.addProduct(prodotto);
        assertTrue(magazziniere.findProduct(magazzino, prodotto));
    }

    @Test
    public void testAggiungiProdottoAlMagazzino(){
        magazziniere.addProductToWarehouse(magazzino, prodotto);
        assertTrue(magazzino.containsProduct(prodotto));
    }

    @Test
    public void testRimozioneProdottoDalMAgazzino(){
        magazziniere.addProductToWarehouse(magazzino, prodotto);
        magazziniere.removeProductToWarehouse(magazzino, prodotto);
        assertFalse(magazzino.containsProduct(prodotto));
    }

    @Test
    public void testUpdateMagazzino(){
        magazzino.addProduct(prodotto);
        magazziniere.UpdateMagazzino(negozio, magazzino, carrello, prodotto);
        assertFalse(magazzino.containsProduct(prodotto));
        assertTrue(carrello.containsProduct(prodotto));
    }
}

