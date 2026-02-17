package resources;

public class Accessori extends Prodotto {
    public Accessori(String type, String name, String size, String brand, String color, String description, float price){
        super(type, name, size, brand, color, price, description);
    }

    @Override
    protected void printProduct(){
        System.out.println("-resources.Prodotto: " + getProductType() + ", Tipo Accessorio: " + getProductName() + ", Marca: " + getProductBrand() + ", Colore: " + getProductColor() +  ", Taglia: " + getProductSize() + ", Prezzo: "+ getProductPrice() + ", Descrizione: " + getProductDescription());
    }



}
