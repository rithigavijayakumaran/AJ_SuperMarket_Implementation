package AJSupermarket2;

import java.util.Map;

public class CommandHandler {
    private final CommandContext context;

    public CommandHandler(Inventory inventory, InventoryManager inventoryManager,Map<Integer,Offer> productOffer,OfferHandler offerHandler ) {
        this.context = new CommandContext(inventory, inventoryManager,productOffer,offerHandler);
    }
    public  void processCommand(String command){
        if(command.startsWith("INVENTORY=>")){
            String data = command.substring("INVENTORY=>".length());
            InputParser<Map<Product,Integer>> parser = new ParseInventoryCommand();
            Service<Map<Product,Integer>> executor = new InventoryService();
            executor.execute(parser.parse(data),context);
        }
        if(command.startsWith("SALE=>")){
            String data = command.substring("SALE=>".length());
            InputParser<Map<Integer,Integer>> parser = new ParseSalesCommand();
            Service<Map<Integer,Integer>> executor = new SaleService();
            executor.execute(parser.parse(data),context);
        }
        if(command.startsWith("STOCK=>")){
            String data = command.substring("STOCK=>".length());
            InputParser<Integer> parser = new ParseStockCommand();
            Service<Integer> executor = new StockService();
            executor.execute(parser.parse(data),context);
        }
        if(command.startsWith("NEW-OFFER=>BuyXMore")){
            String data = command.substring("NEW-OFFER=>".length());
            InputParser<BuyXMoreOffer> parser = new ParseBuyXMoreOfferCommand();
            Service<BuyXMoreOffer> executor = new BuyXMoreOfferService();
            executor.execute(parser.parse(data),context);
        }
    }
}
