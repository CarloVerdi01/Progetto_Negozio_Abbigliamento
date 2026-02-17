import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;

public class Negozio {
    public Negozio(){
        catalogo_negozio = new ArrayList<>();
    }

    public void allestisciNegozioDalMagazzino(ArrayList<Prodotto> p){
        catalogo_negozio.addAll(p);
    }

    public void rimuoviProdotto(Prodotto p){
        catalogo_negozio.remove(p);
    }

    public void aggiungiProdotto(Prodotto p){
        catalogo_negozio.add(p);
    }

    public boolean findProduct(Prodotto p) {
        boolean found = false;
        for (Prodotto prodotto : catalogo_negozio){
            if (prodotto.getProductType().equals(p.getProductType()) &&
                    prodotto.getProductName().equals(p.getProductName()) &&
                    prodotto.getProductBrand().equals(p.getProductBrand()) &&
                    prodotto.getProductSize().equals(p.getProductSize()) &&
                    prodotto.getProductColor().equals(p.getProductColor())) {
                found = true;
                break;                                                                                                  // Esci dal ciclo interno se una corrispondenza viene trovata
            }
        }
        return found;
    }

    public void stampaCatalogo(){
        System.out.println("Catalogo Negozio: ");
        for (Prodotto p : catalogo_negozio){
            p.printProduct();
        }
    }

    private ArrayList<Prodotto> catalogo_negozio;
}
