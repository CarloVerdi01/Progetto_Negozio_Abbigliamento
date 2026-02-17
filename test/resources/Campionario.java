package resources;

import java.util.ArrayList;

public class Campionario {

    private static Campionario instance;                                                                     //è utilizzata per mantenere l'unica istanza condivisa del resources.Campionario, in modo da impedire che venga creata una nuova instanza di campionario da parte di un'altra classe
    private ArrayList<Prodotto> campionario;


    private Campionario(){
        campionario = new ArrayList<>();
    }

    private Campionario(Campionario other) {
        this.campionario = new ArrayList<>(other.campionario);
    }

    public static Campionario getInstance() {
        if (instance == null) {
            instance = new Campionario();
        }
        return instance;
    }

    public ArrayList<Prodotto> trasferisciCampionario() {   //Permette di copiare il campionario per poter inserire i prodotti scelti in magazzino e nel negozio
        return new ArrayList<>(campionario);
    }



    public void addProduct(Prodotto p){
        campionario.add(p);
    }

    public void removeProduct(Prodotto p){
        campionario.remove(p);
    }

    public void stampaCampionario(){
        System.out.println("Prodotti resources.Campionario:");
        for (Prodotto prodotto : campionario){
            prodotto.printProduct();
        }
    }

    public boolean contains(Prodotto prodotto) {
        boolean found = false;
        for (Prodotto p : campionario){
            if (prodotto.equals(p)){
                found = true;
                break;
            }
        }
        return found;
    }



}


