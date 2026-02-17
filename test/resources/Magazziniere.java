package resources;

import java.util.ArrayList;

public class Magazziniere implements ClerkObserver {
    public Magazziniere(String n, String s){
        storeName = n;
        storeSurname = s;
        osservatori = new ArrayList<>();
    }

    public ArrayList<Prodotto> passaAlNegozio(Magazzino m){
        return m.PassaProdottiAlNegozio();
    }

    public Prodotto passaAlCommesso(Magazzino m, Prodotto p){
        return m.passaAlCommesso(p);
    }

    public void inserisciCampionario(Magazzino magazzino, ArrayList<Prodotto> prodotti_campionario){
        magazzino.inserisciProdottiDaCampionario(prodotti_campionario);
    }

    public void printStore(){
        System.out.println("Magazziniere: " + storeName + " " + storeSurname);
    }

    public void printMagazzino(Magazzino m){
        m.printMagazzino();
    }

    public boolean findProduct(Magazzino m, Prodotto p){
        boolean found = m.searchProduct(p);
        return found;
    }

    public void addProductToWarehouse(Magazzino magazzino, Prodotto prodotto){
        magazzino.addProduct(prodotto);
    }

    public void removeProductToWarehouse(Magazzino magazzino, Prodotto prodotto){
        magazzino.removeProduct(prodotto);
    }

    //meotodo per l'observer con il commesso, percmette di effettuare il controllo della presenza del prodotto richiesto dal commesso, se è presente effettua la nortifica al commesso tramite l'altro observer
    @Override
    public void UpdateMagazzino(Negozio n, Magazzino m, Carrello c, Prodotto p){
        boolean found = false;
        found = findProduct(m, p);
        if (found) {
            m.removeProduct(p);
        }
        notify(found, c, p);
    }

    //metodi dell'observer per registrare e rimuovere i commessi che osservano il magazziniere nel caso fosse presnete il prodotto richiesto
    public void registerStoreObserver(StoreObserver observer){
        osservatori.add(observer);
    }

    public void removeStoreObserver(StoreObserver observer){
        osservatori.remove(observer);
    }

    public void notify(boolean f, Carrello c, Prodotto p){
        for (StoreObserver o : osservatori){
            o.UpdateCommesso(f, c, p);
        }
    }




    public void setStoreName(String name){
        storeName = name;
    }

    public void setStoreSurname(String surname){
        storeSurname = surname;
    }

    public String getStoreName(){
        return storeName;
    }

    public String getStoreSurname(){
        return storeSurname;
    }





    private String storeName;
    private String storeSurname;

    private ArrayList<StoreObserver> osservatori;


}

