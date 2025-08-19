package AJSupermarket2;
import java.util.HashMap;
import java.util.Map;

public class Inventory {
    Map<Integer, Product> inventoryProducts = new HashMap<>();
    Map<Integer,Integer> productStock =  new HashMap<>();

    public void addProductToInventory(int id,Product product,int quantity){
        inventoryProducts.put(id,product);
        productStock.put(id,quantity);
    }

    public boolean checkProductExistence(int id){
        return inventoryProducts.containsKey(id);
    }

    public boolean checkProductAvailability(int id,int requiredQuantity){
        int productQuantity = productStock.get(id);
        return productQuantity>=requiredQuantity;
    }

    public Product getProductById(int id){
        return  inventoryProducts.get(id);
    }

    public void updateProductStock(int id, int quantity){
        productStock.put(id,quantity);
    }
    public int getProductQuantity(int id){
        return productStock.get(id);
    }
    public void updateProductStockAfterSale(int id,int quantity){
        int existingQuantity = getProductQuantity(id);
        int remainingQuantity = existingQuantity-quantity;
        updateProductStock(id,remainingQuantity);
    }
}
