package AJSupermarket2;
import java.util.HashMap;
import java.util.Map;

public interface InputParser<T> {
    T parse(String input);
}
class ParseInventoryCommand implements InputParser{

    public Map<Product,Integer> parse(String data){
        Map<Product,Integer> productStock = new HashMap<>();
        String[] parts = data.split("\\|");
        int id = Integer.parseInt(parts[0]);
        String name = parts[1];
        int quantity = Integer.parseInt(parts[2]);
        float price = Float.parseFloat(parts[3]);
        Product product= ProductFactory.createProduct(id,name,price);
        productStock.put(product,quantity);
        return productStock;
    }

}

class ParseStockCommand implements InputParser{
    public Integer parse(String data){
        return Integer.parseInt(data);
    }

}
class ParseSalesCommand implements InputParser{
   public Map<Integer,Integer>parse(String data){

       String[] parts = data.split(";");
       Map<Integer, Integer> sales = new HashMap<>();
       for (String part : parts) {
           String[] sub = part.split("\\|");
           int id = Integer.parseInt(sub[0]);
           int qty = Integer.parseInt(sub[1]);
           sales.put(id, qty);
       }
       return sales;
   }
}
class ParseBuyXMoreOfferCommand implements InputParser{
   public Offer parse(String data){
       String[] parts = data.split("\\|");
       String name = parts[0];
       int offerId = Integer.parseInt(parts[1]);
       int productID = Integer.parseInt(parts[2]);
       int quantity = Integer.parseInt(parts[3]);
       int discount = Integer.parseInt(parts[4]);
       return new BuyXMoreOffer(offerId,productID,quantity,discount);
   }
}


