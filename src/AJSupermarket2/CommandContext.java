package AJSupermarket2;
import java.util.*;
  public class CommandContext {
        private final Inventory inventory;
        private final InventoryManager inventoryManager;
        private final Map<Integer,Offer> productOffer;
        private final OfferHandler offerHandler;

        public CommandContext(Inventory inventory, InventoryManager inventoryManager,Map<Integer,Offer> productOffer,OfferHandler offerHandler) {
            this.inventory = inventory;
            this.inventoryManager = inventoryManager;
              this.productOffer = productOffer;
              this.offerHandler = offerHandler;
        }

        public Inventory getInventory() {
            return inventory;
        }

        public InventoryManager getInventoryManager() {
            return inventoryManager;
        }

        public Map<Integer,Offer> getProductOffer(){
            return productOffer;
        }

      public OfferHandler getOfferHandler() {
          return offerHandler;
      }
  }
