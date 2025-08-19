package AJSupermarket2;
import java.util.*;
public interface Service<T> {
     void execute(T data,CommandContext commandContext);
}

class InventoryService implements Service<Map<Product,Integer>> {
    public void execute(Map<Product, Integer> productlist, CommandContext commandContext) {
        InventoryManager manager = commandContext.getInventoryManager();
        for (Map.Entry<Product, Integer> product : productlist.entrySet()) {
            Product productItem = product.getKey();
            Integer quantity = product.getValue();
            int id = productItem.getId();
            manager.addProductToInventory(id, productItem, quantity);
        }
    }
}
    class StockService implements Service<Integer> {
        public void execute(Integer productID, CommandContext commandContext) {
            Inventory inventory = commandContext.getInventory();
            Product product = inventory.getProductById(productID);
            int quantity = inventory.getProductQuantity(productID);
            System.out.println(product.getName() + "-" + quantity);
        }
    }

    class SaleService implements Service<Map<Integer, Integer>> {

        public void execute(Map<Integer, Integer> saleList, CommandContext commandContext) {

            Inventory inventory = commandContext.getInventory();
            OfferHandler offerHandler = commandContext.getOfferHandler();
            float total = 0;

            for (Map.Entry<Integer, Integer> entry : saleList.entrySet()) {

                int productId = entry.getKey();
                int quantity = entry.getValue();
                Product product = inventory.getProductById(productId);
                if (product != null) {
                    boolean doesProductExistInRepo = inventory.checkProductExistence(productId);
                    if (!doesProductExistInRepo) {
                        System.out.println("Product doesn't Exists , Invalid ProductID- " + productId);
                        return;
                    }
                    boolean isProductInStock = inventory.checkProductAvailability(productId, quantity);
                    if (!isProductInStock) {
                        System.out.println("Product is out of Stock - " + productId);
                        return;
                    }
                    float netPrice = computeNetPrice(product, quantity);
                    boolean isOfferApplied = false;
                    String offerDetail = "N/A";
                    boolean isOfferAvailableToTheProduct = offerHandler.checkAnyOfferApplicableToTheProduct(productId);

                    if (isOfferAvailableToTheProduct) {
                        Offer offer = offerHandler.getOfferApplicableToTheProduct(productId);
                        SaleContext saleContext = SaleContexFactory.createSaleContext(productId,quantity,netPrice,offer);
                        float offerPrice = offer.applyOffer(saleContext);
                        if (offerPrice < netPrice) {
                            isOfferApplied = true;
                            netPrice = offerPrice;
                        }
                        if (isOfferApplied) {
                            offerDetail = String.valueOf(offer.getOfferId());
                        }
                    }
                    total += netPrice;
                    generateBill(product, netPrice, offerDetail, quantity);
                    inventory.updateProductStockAfterSale(productId, quantity);
                }
            }
            displayTotalPrice(total);
        }

        private float computeNetPrice(Product product, int quantity) {
            return product.getPrice() * quantity;
        }

        private void generateBill(Product product, float netPrice, String offerDetail, int quantity) {

            System.out.println(product.getId() + " - " + product.getName() + " - " + quantity + " - " +
                    product.getPrice() + offerDetail + netPrice);
        }

        private void displayTotalPrice(float total) {
            System.out.println("== Total ==");
            System.out.println(total);
            System.out.println("========");
        }
    }


    class BuyXMoreOfferService implements Service<BuyXMoreOffer> {
        public void execute(BuyXMoreOffer offer, CommandContext context) {
            Map<Integer, Offer> productOffer = context.getProductOffer();
            productOffer.put(offer.getOfferProductId(), offer);
            System.out.println("New Offer Added");
        }
    }


