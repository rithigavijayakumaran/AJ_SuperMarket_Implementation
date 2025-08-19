package AJSupermarket2;

public interface Offer {
    int getOfferId();
    int getOfferProductId();
    float applyOffer(SaleContext saleContext);
}

interface BuyXMoreOfferDetail extends  Offer{
    int getQuantity();
    int getDiscountPercent();
}
class BuyXMoreOffer implements BuyXMoreOfferDetail{
   private int offerId;
   private int productId;
   int quantity;
   private int discountPercent;

    public BuyXMoreOffer(int offerId, int productId, int quantity, int discountPercent) {
        this.offerId = offerId;
        this.productId = productId;
        this.quantity = quantity;
        this.discountPercent = discountPercent;
    }
    @Override
    public int getOfferId() {
        return offerId;
    }
    @Override
    public int getOfferProductId() {
        return productId;
    }
   @Override
    public int getQuantity() {
        return quantity;
    }
    @Override
    public int getDiscountPercent() {
        return discountPercent;
    }

    public float applyOffer(SaleContext saleContext) {
        int quantity = saleContext.getQuantity();
        float netPrice = saleContext.getNetPrice();
        Offer offer = saleContext.getOffer();
        if (offer instanceof BuyXMoreOfferDetail) {
            BuyXMoreOfferDetail buyXMoreOfferDetail = (BuyXMoreOfferDetail) offer;

            if (isMinimumQuantityConditionSatisfied(quantity, buyXMoreOfferDetail)) {
                float discountAmount = calculateDiscountAmount(netPrice, buyXMoreOfferDetail.getDiscountPercent());
                float payableAmount = netPrice - discountAmount;
                return payableAmount;
            }
        }
        return netPrice;
    }

    private float calculateDiscountAmount(float netPrice,int discountPercent){
        return (float) discountPercent /100 * netPrice;

    }

    private boolean isMinimumQuantityConditionSatisfied(int quantity,BuyXMoreOfferDetail offer){
        int minimumQuantityRequired = offer.getQuantity();
        if(minimumQuantityRequired<=quantity){
            return  true;
        }
        return false;
    }
}

