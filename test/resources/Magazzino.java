package resources;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;

public class Magazzino {
    public Magazzino() {
        magazzino = new ArrayList<>();
    }

    ;

    public void inserisciProdottiDaCampionario(ArrayList<Prodotto> prodottiCampionario) {       //Inserisce tutti i prodotti del campionario nel magazzino
        magazzino.addAll(prodottiCampionario);
    }


    public ArrayList<Prodotto> PassaProdottiAlNegozio() {
        ArrayList<Prodotto> vestitiDaTrasferire = new ArrayList<>();
        Iterator<Prodotto> iterator = magazzino.iterator();
        while (iterator.hasNext()) {
            Prodotto prodotto = iterator.next();
            boolean found = false;
            for (Prodotto p : vestitiDaTrasferire) {
                if (prodotto.getProductType().equals(p.getProductType()) &&
                        prodotto.getProductName().equals(p.getProductName()) &&
                        prodotto.getProductBrand().equals(p.getProductBrand())) {
                    found = true;
                    break; // Esci dal ciclo interno se una corrispondenza viene trovata
                }
            }
            if (!found) {
                vestitiDaTrasferire.add(prodotto);
                iterator.remove();// Rimuovi il prodotto in modo sicuro dalla lista originale
            }
        }
        return vestitiDaTrasferire;
    }

    public Prodotto passaAlCommesso(Prodotto p){
        magazzino.remove(p);
        return p;
    }

    public boolean searchProduct(Prodotto p){
        boolean found = false;
        for (Prodotto prodotto : magazzino){
            if (prodotto.getProductType().equals(p.getProductType()) &&
                    prodotto.getProductName().equals(p.getProductName()) &&
                    prodotto.getProductBrand().equals(p.getProductBrand()) &&
                    prodotto.getProductSize().equals(p.getProductSize())
                    && prodotto.getProductColor().equals(p.getProductColor())) {
                found = true;
                break;// Esci dal ciclo interno se una corrispondenza viene trovata
            }
        }
        return found;
    }

    public void printMagazzino(){
        System.out.println("Prodotti in magazzino: ");
        for (Prodotto prodotto : magazzino){
            prodotto.printProduct();
        }
    }

    public boolean containsProducts(ArrayList<Prodotto> lista){
        boolean found = false;
        for (Prodotto prodotto : lista) {
            for (Prodotto p : magazzino) {
                if (prodotto == p) {
                    found = true;
                    break;
                }
            }
        }
        return found;
    }

    public boolean containsProduct(Prodotto prodotto){
        boolean found = false;
            for (Prodotto p : magazzino) {
                if (prodotto.equals(p)) {
                    found = true;
                    break;
                }
            }
        return found;
    }



    public void addProduct(Prodotto p){
        magazzino.add(p);
    }

    public void removeProduct(Prodotto p){
        magazzino.remove(p);
    }

    public void stampaProdottiMagazzino(){
        for (Prodotto prodotto : magazzino){
            prodotto.printProduct();
        }
    }

    private ArrayList<Prodotto> magazzino;


}

