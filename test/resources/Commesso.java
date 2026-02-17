package resources;

import java.util.ArrayList;
import org.junit.Test;

public class Commesso implements CarrelloFactory, StoreObserver {
    public Commesso(String n, String s){  //FIXME aggiungere altri attributi commesso
        clerkName = n;
        clerkSurname = s;
        observers = new ArrayList<>();
        osservatori_direzione = new ArrayList<>();
    }

    public void AllestisciNegozio(Negozio n, ArrayList<Prodotto> lp){
        n.allestisciNegozioDalMagazzino(lp);
    }


    public boolean cercaInNegozio(Negozio n, Prodotto p){
        return n.findProduct(p);
    }

    public void rimuoviDaNegozio(Negozio n, Prodotto p){ n.rimuoviProdotto(p); }

    public void aggiungiAlNegozio(Negozio n, Prodotto p){n.aggiungiProdotto(p);}

    public void StampaCatalogoNegozio(Negozio n){
        n.stampaCatalogo();
    }


    @Override
    public Carrello creaCarrello(){
        return new Carrello();
    }

    public void elencaProdottiCarrello(Carrello c){
        c.printCart();
    }

    public void printClerk(){
        System.out.println("Commesso: " + clerkName+ " " + clerkSurname);
    }

    public void addProductToCart(Negozio n, Magazzino m, Carrello c, Prodotto p){

        boolean found = cercaInNegozio(n, p);
        if (found){
            c.addProduct(p);
            n.rimuoviProdotto(p);
        }
        else {
            notifyStore(n, m, c, p);
        }
    }


    //metodo per far pagare i clienti in modo da poi poter cancellare il carrello e mandare la registrazione del cliente al direttore

    public void payCart(Carrello carrello, String name, String surname, String number){
        Cliente nuovo_cliente = new Cliente(name, surname, number);
        notifyDirector(nuovo_cliente);
        carrello.printBill();
        carrello.svuotaCarrello();
    }


    //override metodo update per observer, il magazziniere mi dice se è presente un prodotto in magazzino e se è prresente il commesso lo aggiunge al carrello
    @Override
    public void UpdateCommesso(boolean f, Carrello c, Prodotto p){
        if (f) {
            c.addProduct(p);
        }
        else{
            System.out.println("Prodotto non disponibile!");
        }
    }



    public void removeProductFromCart(Negozio n, Carrello c, Prodotto p){
        c.removeProduct(p);
        n.aggiungiProdotto(p);
    }


    //metodi per l'observer con il magazziniere, per registrare e rimuovere i magazzinieri che orsservano il commesso nel caso di richieste di prodotti
    public void registerClerkObserver(ClerkObserver osservatore){
        observers.add(osservatore);
    }

    public void removeClerkObserver(ClerkObserver osservatore){
        observers.remove(osservatore);
    }

    public void notifyStore(Negozio negozio, Magazzino magazzino, Carrello carrello , Prodotto prodotto){
        for (ClerkObserver observer : observers){
            observer.UpdateMagazzino(negozio, magazzino , carrello , prodotto);
        }
    }


    //meotdi per l'observer con il direttore, per registrare i direttori che osservamo il commesso nel naso di comunica di registrazione di un nuovo cliente
    public void registerClientObserver(ClientObserver osservatore){
        osservatori_direzione.add(osservatore);
    }

    public void removeClientObserver(ClientObserver osservatore){
        osservatori_direzione.remove(osservatore);
    }
    public void notifyDirector(Cliente cliente) {
        for (ClientObserver c : osservatori_direzione) {
            c.UpdateListaClienti(cliente);
        }
    }


    public void setClerkName(String name){
        clerkName = name;
    }

    public void setClerkSurname(String surname){
        clerkSurname = surname;
    }

    public String getClerkName(){
        return clerkName;
    }

    public String getClerkSurname(){
        return clerkSurname;
    }



    private String clerkName;
    private String clerkSurname;

    private ArrayList<ClerkObserver> observers;
    private ArrayList<ClientObserver> osservatori_direzione;
}

