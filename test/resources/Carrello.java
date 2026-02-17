package resources;

import org.junit.Test;

import java.util.ArrayList;

public class Carrello {

    public Carrello(){
        cart = new ArrayList<>();
    }



    public void addProduct(Prodotto p){
        cart.add(p);
    }

    public void removeProduct(Prodotto p){
        cart.remove(p);
    }


    public void printCart(){
        System.out.println("resources.Carrello: " );
        for (Prodotto prodotto : cart){
            prodotto.printProduct();
        }

    }


    public void printBill(){
        int sum = 0;
        System.out.println("Scontrino: ");
        for (Prodotto prodotto : cart){
            System.out.println("-" + prodotto.getProductName() +" " + prodotto.getProductPrice() + " +");
            sum+=prodotto.getProductPrice();
        }
        System.out.println("--Totale: " + sum + " €");
    }


    public void svuotaCarrello(){
        cart.clear();
    }

    public boolean containsProduct(Prodotto prodotto) {
        boolean found = false;
        for (Prodotto p : cart){
            if (p.equals(prodotto)) {
                found = true;
                break;
            }
        }
        return found;
    }





    private ArrayList<Prodotto> cart;



}

