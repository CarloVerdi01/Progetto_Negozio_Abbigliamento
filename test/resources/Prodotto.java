package resources;

import java.util.Objects;
public abstract class Prodotto {
    public Prodotto(String type, String name, String size, String brand, String color, float price, String description){//FIXME rivedere quali attributi utilizzare come base per tutti i prodotti
        productType = type;
        productName = name;
        productSize = size;
        productBrand = brand;
        productColor = color;
        productDescription = description;
        productPrice = price;
    }


    public boolean equals(Prodotto prodotto) {
        return Objects.equals(productType, prodotto.productType) &&
                Objects.equals(productName, prodotto.productName) &&
                Objects.equals(productBrand, prodotto.productBrand) &&
                Objects.equals(productColor, prodotto.productColor) &&
                Objects.equals(productDescription, prodotto.productDescription) &&
                Objects.equals(productSize, prodotto.productSize);
    }

    protected abstract void printProduct();

    public void setProductType(String t){
        productType = t;
    }

    public void setProductName(String n){
        productName = n;
    }

    public void setProductSize(String s){
        productSize = s;
    }

    public void setProductBrand(String b){
        productBrand = b;
    }

    public void setProductColor(String c){
        productColor = c;
    }

    public void setProductDescription(String d){
        productDescription = d;
    }

    public void setProductPrice(float p){
        productPrice = p;
    }

    public String getProductType(){
        return productType;
    }

    public String getProductName(){
        return productName;
    }

    public String getProductSize(){
        return productSize;
    }

    public String getProductBrand(){
        return productBrand;
    }

    public String getProductColor(){
        return productColor;
    }

    public String getProductDescription(){
        return productDescription;
    }

    public float getProductPrice() {return productPrice;}





    private String productType;
    private String productName;
    private String productSize;
    private String productBrand;
    private String productColor;
    private String productDescription;

    private float productPrice;

}

