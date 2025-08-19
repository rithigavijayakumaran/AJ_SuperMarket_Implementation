package AJSupermarket2;

public class SaleContext {
    private int productId;
    private int quantity;
    private float netPrice;
    private Offer offer;
    public SaleContext(int productId, int quantity, float netPrice,Offer offer) {
        this.productId = productId;
        this.quantity = quantity;
        this.netPrice = netPrice;
        this.offer = offer;
    }

    public int getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public float getNetPrice() { return netPrice; }
    public Offer getOffer(){ return offer;}
}

class SaleContexFactory{
    public static SaleContext createSaleContext(int productId,int quantity,float netPrice,Offer offer){
        return new SaleContext(productId,quantity,netPrice,offer);
    }
}