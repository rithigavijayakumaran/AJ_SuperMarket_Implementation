package AJSupermarket2;

import java.util.HashMap;
import java.util.Map;

public class SuperMarket {
    public Inventory inventory ;
    public SuperMarketManager manager;
    public InventoryManager inventoryManager;
    public CommandHandler commandHandler;
    public OfferHandler offerHandler;
    Map<Integer,Offer> offerProducts = new HashMap<>();

    public SuperMarket(){
        this.inventory = new Inventory();
        this.manager = new SuperMarketManager();
        this.inventoryManager =new InventoryManager(inventory);
        this.offerHandler = new OfferHandler(offerProducts);
        this.commandHandler = new CommandHandler(inventory,inventoryManager,offerProducts,offerHandler);

    }
    public void start(){
        while(true){
            String command = manager.getCommand();
            callCommandHandler(command);
        }
    }

    public void callCommandHandler(String command){
        commandHandler.processCommand(command);
    }




}
