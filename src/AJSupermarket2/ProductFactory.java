package AJSupermarket2;

public class ProductFactory {
    public static Product createProduct(int id, String name, float price){
        return new Product(id,name,price);
    }
}
