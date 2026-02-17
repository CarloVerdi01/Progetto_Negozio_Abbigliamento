package resources;

public class Abbigliamento extends Prodotto {
    public Abbigliamento(String type, String name, String size, String brand, float price, String color, String description ){
        super(type, name, size, brand, color, price, description);
    }

    @Override
    protected void printProduct(){
        System.out.println("-Prodotto: " + getProductType() + ", Tipo di abbigliamento: " + getProductName() + ", Brand: " + getProductBrand() + ", Taglia: " + getProductSize() + ", Colore: " + getProductColor() + ", Prezzo: " + getProductPrice() + ", Descrizione: " + getProductDescription() );
    }




}

