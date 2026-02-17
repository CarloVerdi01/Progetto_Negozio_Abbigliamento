package resources;

import resources.Prodotto;

public class Shoes extends Prodotto {
    public Shoes(String type, String name, String size, String brand, float price, String color, String description){ //FIXME riguardare attributi
        super(type, name, size, brand, color, price, description);
    }

    @Override
    protected void printProduct(){
        System.out.println("-resources.Prodotto: "+ getProductType() + ", Modello: " + getProductName() + ", Marca: "+ getProductBrand() + ", Taglia: " + getProductSize() + ", Colore: " + getProductColor() + ", Prezzo: " + getProductPrice() + ", Descrizione: " + getProductDescription());
    }




}

