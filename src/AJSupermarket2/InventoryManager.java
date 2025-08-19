package AJSupermarket2;
public class InventoryManager {
    private Inventory inventory;
    public InventoryManager(Inventory inventory){
        this.inventory=inventory;
    }
    public void addProductToInventory(int id,Product product,int quantity){
        if(inventory.checkProductExistence(id)){
            inventory.updateProductStock(id,quantity);
            System.out.println("Product already exists!,Updated the Quantity");
        }else{
            inventory.addProductToInventory(id,product,quantity);
            System.out.println("Product addded to Inventory");
        }
    }

}
